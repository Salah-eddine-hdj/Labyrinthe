package view;

import controller.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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
import view.LabyrintheObservateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Random;
import javafx.scene.paint.Color;

public class NiveauLibre implements LabyrintheObservateur {

    private final Labyrinthe labyrinthe;
    private final GameController controller;
    private GridPane grid;
    private Stage stage;
    private Scene menuScene;
    private final static int SCREEN_WIDTH = 1920;
    private final static int SCREEN_HEIGHT = 1080;
    private boolean vueLimitee;

    private boolean fondFonceActive = false;
    // final Image murImg_ = new Image("src/view/ressources/TIE_Fighter.png");
    
    Image joueurImg = new Image(getClass().getResource("/view/ressources/R2D2.png").toExternalForm());
    Image sortieImg = new Image(getClass().getResource("/view/ressources/yoda.png").toExternalForm());
    Image videImg = new Image(getClass().getResource("/view/ressources/fond.png").toExternalForm());
    Image murImg = new Image(getClass().getResource("/view/ressources/TIE_Fighter.png").toExternalForm());
    Image murImg2 = new Image(getClass().getResource("/view/ressources/etoile_noire.png").toExternalForm());
    Image murImg3 = new Image(getClass().getResource("/view/ressources/faucon_millenium.png").toExternalForm());

    // Méthode Statique de Factory (appelée par ModeLibre)
    public static Scene getScene(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        NiveauLibre niveauLibre = new NiveauLibre(primaryStage, previousScene, lab, ctrl, vueLimitee);
        return niveauLibre.createScene();
    }


    // Constructeur (reçoit le Modèle et le Contrôleur)
    public NiveauLibre(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        this.stage = primaryStage;
        this.menuScene = previousScene;
        this.labyrinthe = lab;
        this.controller = ctrl;
        this.vueLimitee = vueLimitee;
        this.labyrinthe.ajouterObservateur(this);
        if (this.controller != null) {
            this.controller.setView(this);
        }
    }

    // Méthode pour créer et configurer la scène
    public Scene createScene() {
        VBox vBox = new VBox(20);
        HBox hBox = new HBox(20);
        this.grid = new GridPane();
        grid.setAlignment(javafx.geometry.Pos.CENTER);
        Label description = new Label("Utilisez les touches fléchées pour déplacer R2D2 jusqu'à Yoda !");
        description.setAlignment(javafx.geometry.Pos.CENTER);
        description.setTextFill(Color.BLACK);
        description.setMaxWidth(Double.MAX_VALUE); // Fait en sorte que le label prenne toute la largeur disponible

        update(labyrinthe);

        CheckBox checkboxFond = new CheckBox("Mode daltonien");
        checkboxFond.selectedProperty().addListener((obs, oldValue, newValue) -> {
            fondFonceActive = newValue; // Met à jour l'état du mode daltonien
            if (newValue) {
                grid.setStyle("-fx-background-color: #1a1a1a;");
            } else {
                grid.setStyle("-fx-background-color: white;");
            }
        });

        Button retourBtn = new Button("Retour");
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });

        hBox.setAlignment(javafx.geometry.Pos.CENTER);
        hBox.getChildren().addAll(checkboxFond, retourBtn);
        vBox.getChildren().addAll(grid, description, hBox);

        Scene scene = new Scene(vBox, SCREEN_WIDTH, SCREEN_HEIGHT);

        scene.setOnKeyPressed(controller::handleKeyPress);

        return scene;
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        double margin = 40; // marge autour du labyrinthe
        double availableWidth = SCREEN_WIDTH - margin;
        double availableHeight = SCREEN_HEIGHT - margin - 200; // laisse de la place en bas pour le bouton "Retour"
        double cellWidth = availableWidth / largeur;
        double cellHeight = availableHeight / hauteur;
        double cellSize = Math.min(cellWidth, cellHeight); // redimensionne les cases pour qu'elles soient carrées

        int rayon = 3; // rayon de la vue du joueur

        boolean[][] casesMarquees = new boolean[hauteur][largeur]; // marque les cases déjà utilisées

        // Trouver la position du joueur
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

                if (vueLimitee) { // Gestion de la vue du joueur
                    int dist = Math.abs(i - joueurX) + Math.abs(j - joueurY);
                    if (dist > rayon) {
                        Rectangle obscur = new Rectangle(cellSize, cellSize);
                        obscur.setFill(Color.BLACK);
                        grid.add(obscur, j, i);
                        continue;
                    }
                }

                if (casesMarquees[i][j])
                    continue;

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
                        // Condition pour afficher l'etoile noire (2x2 murs)
                        if (i + 1 < hauteur && j + 1 < largeur &&
                                lab.getCell(i, j).getType() == CellType.MUR &&
                                lab.getCell(i + 1, j).getType() == CellType.MUR &&
                                lab.getCell(i, j + 1).getType() == CellType.MUR &&
                                lab.getCell(i + 1, j + 1).getType() == CellType.MUR &&
                                !casesMarquees[i][j] && !casesMarquees[i + 1][j] && !casesMarquees[i][j + 1]
                                && !casesMarquees[i + 1][j + 1]) {

                            // Condition pour afficher le faucon millenium (2x3 murs)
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
                            casesMarquees[i][j] = casesMarquees[i + 1][j] = casesMarquees[i][j
                                    + 1] = casesMarquees[i + 1][j + 1] = true;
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
    }
}