package view;

import controller.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.Cells;
import model.labyrinthe.CellType;
import model.labyrinthe.Labyrinthe;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

public class NiveauLibre implements LabyrintheObservateur {

    private final Labyrinthe labyrinthe;
    private final GameController controller;
    private GridPane grid;
    private Stage stage;
    private Scene menuScene;
    private final static int SCREEN_WIDTH = 1920;
    private final static int SCREEN_HEIGHT = 1080;
    private boolean vueLimitee;
    private Canvas minimap;
    private Pane minimapPane;
    private final int MINIMAP_SIZE = 200; // largeur et hauteur de la mini map

    private boolean fondFonceActive = false;
    
    // Chargement des images
    Image joueurImg = new Image(getClass().getResourceAsStream("/ressources/R2D2.png"));
    Image sortieImg = new Image(getClass().getResourceAsStream("/ressources/yoda.png"));
    Image videImg = new Image(getClass().getResourceAsStream("/ressources/fond.png"));
    Image murImg = new Image(getClass().getResourceAsStream("/ressources/TIE_Fighter.png"));
    Image murImg2 = new Image(getClass().getResourceAsStream("/ressources/etoile_noire.png"));
    Image murImg3 = new Image(getClass().getResourceAsStream("/ressources/faucon_millenium.png"));

    // Méthode Statique de Factory
    public static Scene getScene(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        NiveauLibre niveauLibre = new NiveauLibre(primaryStage, previousScene, lab, ctrl, vueLimitee);
        return niveauLibre.createScene();
    }

    // Constructeur
    public NiveauLibre(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        this.stage = primaryStage;
        this.menuScene = previousScene;
        this.labyrinthe = lab;
        this.controller = ctrl;
        this.vueLimitee = vueLimitee;
        this.labyrinthe.ajouterObservateur(this);
        this.minimap = new Canvas(MINIMAP_SIZE, MINIMAP_SIZE);
        this.minimapPane = new StackPane(minimap);
        // Style de la minimap pour qu'elle ressorte bien
        minimapPane.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-border-color: #00eaff; -fx-border-width: 1px;");
        if (this.controller != null) {
            this.controller.setView(this);
        }
    }

    // --- MODIFICATIONS PRINCIPALES ICI ---
    public Scene createScene() {
        // 1. Création des conteneurs
        VBox vBoxInfomationsJeux = new VBox(15); // Espacement vertical dans la boite d'info
        VBox vBoxGlobale = new VBox(10);
        HBox hBoxControles = new HBox(30); // Espacement entre Checkbox et Bouton
        HBox hBoxEnBas = new HBox(20); // Espacement entre Info et Minimap

        // 2. Configuration de la grille
        this.grid = new GridPane();
        grid.setAlignment(javafx.geometry.Pos.CENTER);
        // IMPORTANT : Transparent par défaut pour voir le GIF
        grid.setStyle("-fx-background-color: transparent;"); 

        // 3. Configuration du Label (Description)
        Label description = new Label("Utilisez les touches fléchées pour déplacer R2D2 jusqu'à Yoda !");
        description.setAlignment(javafx.geometry.Pos.CENTER);
        // Style Star Wars : Police, couleur jaune, taille
        description.setStyle("-fx-font-family: 'StarJedi'; -fx-font-size: 20px; -fx-text-fill: #f5d86f; -fx-effect: dropshadow(gaussian, black, 2, 1, 0, 0);");
        description.setMaxWidth(Double.MAX_VALUE);

        update(labyrinthe);

        // 4. CheckBox Mode Daltonien
        CheckBox checkboxFond = new CheckBox("Mode daltonien");
        // Style du texte de la checkbox pour être lisible
        checkboxFond.setStyle("-fx-font-family: 'StarJedi'; -fx-font-size: 16px; -fx-text-fill: white;");
        
        checkboxFond.selectedProperty().addListener((obs, oldValue, newValue) -> {
            fondFonceActive = newValue;
            if (newValue) {
                // Mode daltonien : Fond uni foncé
                grid.setStyle("-fx-background-color: #1a1a1a;");
            } else {
                // Mode normal : Fond transparent pour voir le GIF
                grid.setStyle("-fx-background-color: transparent;");
            }
        });

        // 5. Bouton Retour stylisé
        Button retourBtn = new Button("Retour");
        retourBtn.getStyleClass().add("quitter-button"); // Utilise ton style CSS rouge
        
        // Dimensions adaptées (similaires au menu mais peut-être un peu plus petit si besoin)
        retourBtn.setPrefWidth(250);
        retourBtn.setPrefHeight(60);
        
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });
        
        // 6. Assemblage des éléments du bas
        hBoxControles.setAlignment(javafx.geometry.Pos.CENTER);
        hBoxControles.getChildren().addAll(checkboxFond, retourBtn);

        vBoxInfomationsJeux.setAlignment(javafx.geometry.Pos.CENTER);
        vBoxInfomationsJeux.getChildren().addAll(description, hBoxControles);
        
        // Application du style "menu-vbox" au conteneur d'info pour le cadre bleu/transparent
        vBoxInfomationsJeux.getStyleClass().add("menu-vbox");
        // On écrase un peu le padding du CSS original pour gagner de la place si nécessaire
        vBoxInfomationsJeux.setStyle("-fx-padding: 15px 50px;"); 

        hBoxEnBas.setAlignment(javafx.geometry.Pos.CENTER);
        hBoxEnBas.getChildren().addAll(vBoxInfomationsJeux, minimapPane);

        vBoxGlobale.setAlignment(javafx.geometry.Pos.CENTER);
        vBoxGlobale.getChildren().addAll(grid, hBoxEnBas);

        Scene scene = new Scene(vBoxGlobale, SCREEN_WIDTH, SCREEN_HEIGHT);

        // 7. Chargement du CSS
        // Cela appliquera automatiquement le GIF sur le background via la classe .root
        scene.getStylesheets().add(getClass().getResource("/ressources/starwars.css").toExternalForm());
        
        scene.setOnKeyPressed(controller::handleKeyPress);

        return scene;
    }

    private void afficheMiniMap(Labyrinthe lab) {
        GraphicsContext gc = minimap.getGraphicsContext2D();
        gc.clearRect(0, 0, MINIMAP_SIZE, MINIMAP_SIZE);

        int h = lab.getHauteur();
        int w = lab.getLargeur();

        double cellW = MINIMAP_SIZE / (double) w;
        double cellH = MINIMAP_SIZE / (double) h;

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                CellType t = lab.getCell(i, j).getType();

                switch (t) {
                    case MUR -> gc.setFill(Color.BLACK);
                    case VIDE, CHEMIN -> gc.setFill(Color.WHITE);
                    case SORTIE -> gc.setFill(Color.GREEN);
                    case JOUEUR -> gc.setFill(Color.BLUE);
                }
                gc.fillRect(j * cellW, i * cellH, cellW, cellH);
            }
        }
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        double margin = 40;
        // Ajustement de l'espace disponible pour laisser la place au panneau du bas stylisé
        double availableWidth = SCREEN_WIDTH - margin;
        double availableHeight = SCREEN_HEIGHT - margin - 250; 
        
        double cellWidth = availableWidth / largeur;
        double cellHeight = availableHeight / hauteur;
        double cellSize = Math.min(cellWidth, cellHeight);

        int rayon = 3;
        boolean[][] casesMarquees = new boolean[hauteur][largeur];

        int joueurX = -1, joueurY = -1;
        for (int a = 0; a < hauteur; a++) {
            for (int b = 0; b < largeur; b++) {
                if (lab.getCell(a, b).getType() == CellType.JOUEUR) {
                    joueurX = a;
                    joueurY = b;
                }
            }
        }

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {

                if (vueLimitee) {
                    int dist = Math.abs(i - joueurX) + Math.abs(j - joueurY);
                    if (dist > rayon) {
                        Rectangle obscur = new Rectangle(cellSize, cellSize);
                        obscur.setFill(Color.BLACK);
                        grid.add(obscur, j, i);
                        continue;
                    }
                }

                if (casesMarquees[i][j]) continue;

                Cells c = lab.getCell(i, j);
                ImageView imgView = null;

                switch (c.getType()) {
                    case JOUEUR -> {
                        StackPane joueurCell = new StackPane();
                        joueurCell.setPrefSize(cellSize, cellSize);

                        if (fondFonceActive) {
                            Rectangle fondRouge = new Rectangle(cellSize, cellSize);
                            fondRouge.setFill(Color.BLUE);
                            joueurCell.getChildren().add(fondRouge);
                        }

                        ImageView joueurView = new ImageView(joueurImg);
                        joueurView.setFitWidth(cellSize);
                        joueurView.setFitHeight(cellSize);
                        joueurCell.getChildren().add(joueurView);

                        grid.add(joueurCell, j, i);
                        casesMarquees[i][j] = true;
                    }
                    case MUR -> {
                        if (i + 1 < hauteur && j + 1 < largeur &&
                                lab.getCell(i, j).getType() == CellType.MUR &&
                                lab.getCell(i + 1, j).getType() == CellType.MUR &&
                                lab.getCell(i, j + 1).getType() == CellType.MUR &&
                                lab.getCell(i + 1, j + 1).getType() == CellType.MUR &&
                                !casesMarquees[i][j] && !casesMarquees[i + 1][j] && !casesMarquees[i][j + 1]
                                && !casesMarquees[i + 1][j + 1]) {

                            if (i + 2 < hauteur && j + 1 < largeur &&
                                    lab.getCell(i + 2, j).getType() == CellType.MUR &&
                                    lab.getCell(i + 2, j + 1).getType() == CellType.MUR &&
                                    !casesMarquees[i + 2][j] && !casesMarquees[i + 2][j + 1]) {
                                ImageView fauconView = new ImageView(murImg3);
                                fauconView.setFitWidth(cellSize * 2);
                                fauconView.setFitHeight(cellSize * 3);
                                grid.add(fauconView, j, i, 2, 3);
                                casesMarquees[i + 2][j] = casesMarquees[i + 2][j + 1] = true;
                            } else {
                                ImageView etoileView = new ImageView(murImg2);
                                etoileView.setFitWidth(cellSize * 2);
                                etoileView.setFitHeight(cellSize * 2);
                                grid.add(etoileView, j, i, 2, 2);
                            }
                            casesMarquees[i][j] = casesMarquees[i + 1][j] = casesMarquees[i][j + 1] = casesMarquees[i + 1][j + 1] = true;
                        } else
                            imgView = new ImageView(murImg);
                    }
                    case SORTIE -> {
                        StackPane sortieCell = new StackPane();
                        sortieCell.setPrefSize(cellSize, cellSize);
                        if (fondFonceActive) {
                            Rectangle fondRouge = new Rectangle(cellSize, cellSize);
                            fondRouge.setFill(Color.GREEN);
                            sortieCell.getChildren().add(fondRouge);
                        }
                        ImageView joueurView = new ImageView(sortieImg);
                        joueurView.setFitWidth(cellSize);
                        joueurView.setFitHeight(cellSize);
                        sortieCell.getChildren().add(joueurView);
                        grid.add(sortieCell, j, i);
                        casesMarquees[i][j] = true;
                    }
                    case VIDE, CHEMIN -> imgView = new ImageView(videImg);
                    default -> {
                        Rectangle rect = new Rectangle(cellSize, cellSize);
                        rect.setFill(Color.BLACK);
                        grid.add(rect, j, i);
                    }
                }

                if (imgView != null && c.getType() != CellType.SORTIE) {
                    imgView.setFitWidth(cellSize);
                    imgView.setFitHeight(cellSize);
                    grid.add(imgView, j, i);
                    casesMarquees[i][j] = true;
                }
            }
        }
        afficheMiniMap(lab);
    }
}