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
import model.labyrinthe.PerfectLabyrinthe; // NOUVEAU
import view.LabyrintheObservateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.geometry.Insets;
import javafx.scene.shape.Line; // NOUVEAU
import javafx.scene.layout.Background; // NOUVEAU
import javafx.scene.layout.BackgroundFill; // NOUVEAU
import javafx.scene.layout.CornerRadii; // NOUVEAU

import java.util.Random;
// import javafx.scene.paint.Color; // Déjà importé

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
    
    // Les ressources doivent être accessibles via le classpath
    Image joueurImg = new Image(getClass().getResourceAsStream("/ressources/R2D2.png"));
    Image sortieImg = new Image(getClass().getResourceAsStream("/ressources/yoda.png"));
    Image videImg = new Image(getClass().getResourceAsStream("/ressources/fond.png"));
    Image murImg = new Image(getClass().getResourceAsStream("/ressources/TIE_Fighter.png"));
    Image murImg2 = new Image(getClass().getResourceAsStream("/ressources/etoile_noire.png"));
    Image murImg3 = new Image(getClass().getResourceAsStream("/ressources/faucon_millenium.png"));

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
        this.minimap = new Canvas(MINIMAP_SIZE, MINIMAP_SIZE);
        this.minimapPane = new StackPane(minimap);
        minimapPane.setStyle("-fx-background-color: rgba(0,0,0,0.5); -fx-padding: 5;");
        if (this.controller != null) {
            this.controller.setView(this);
        }
    }

    // Méthode pour créer et configurer la scène
    public Scene createScene() {
        VBox vBoxInfomationsJeux = new VBox(20);
        VBox vBoxGlobale = new VBox(20);
        HBox hBox = new HBox(20);
        HBox hBoxEnBas = new HBox(20);
        
        // Initialiser la grille avec un Pane général si c'est un PerfectLabyrinthe
        // Pour les PerfectLabyrinthe, on préfère un Pane pour dessiner les lignes minces
        if (labyrinthe instanceof PerfectLabyrinthe) {
            this.grid = new GridPane(); // On utilise toujours GridPane pour aligner les cellules, mais on dessine les murs par-dessus ou à côté
        } else {
            this.grid = new GridPane();
        }

        grid.setAlignment(javafx.geometry.Pos.CENTER);
        Label description = new Label("Utilisez les touches fléchées pour déplacer R2D2 jusqu'à Yoda !");
        description.setAlignment(javafx.geometry.Pos.CENTER);
        description.setTextFill(Color.BLACK);
        description.setMaxWidth(Double.MAX_VALUE);

        update(labyrinthe);

        CheckBox checkboxFond = new CheckBox("Mode daltonien");
        checkboxFond.selectedProperty().addListener((obs, oldValue, newValue) -> {
            fondFonceActive = newValue;
            // La couleur de fond est gérée par la méthode de mise à jour si la cellule est VIDE/CHEMIN/JOUEUR/SORTIE
            update(labyrinthe); 
        });

        Button retourBtn = new Button("Retour");
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });
        
        hBoxEnBas.setAlignment(javafx.geometry.Pos.CENTER);
        hBox.getChildren().addAll(checkboxFond, retourBtn);
        vBoxInfomationsJeux.getChildren().addAll(description, hBox);
        hBoxEnBas.getChildren().addAll(vBoxInfomationsJeux, minimapPane);
        vBoxGlobale.getChildren().addAll(grid, hBoxEnBas);

        Scene scene = new Scene(vBoxGlobale, SCREEN_WIDTH, SCREEN_HEIGHT);

        scene.setOnKeyPressed(controller::handleKeyPress);

        return scene;
    }

    private void afficheMiniMap(Labyrinthe lab) {
        // La logique de la minimap n'a pas besoin de changement majeur car elle se base
        // sur CellType, qui est commun aux deux modèles,
        // même si le PerfectLabyrinthe n'a pas de CellType.MUR dans ses cases
        // (les murs sont entre les cases).
        // Cependant, comme la structure de Cells est conservée dans PerfectLabyrinthe,
        // on suppose qu'elle fonctionne.
        
        GraphicsContext gc = minimap.getGraphicsContext2D();
        gc.clearRect(0, 0, MINIMAP_SIZE, MINIMAP_SIZE);

        int h = lab.getHauteur();
        int w = lab.getLargeur();

        double cellW = MINIMAP_SIZE / (double) w;
        double cellH = MINIMAP_SIZE / (double) h;
        
        // Si c'est un PerfectLabyrinthe, toutes les cases sont vues comme VIDE/CHEMIN,
        // sauf le joueur et la sortie.
        
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                CellType t = lab.getCell(i, j).getType();

                switch (t) {
                    case MUR -> gc.setFill(Color.BLACK); // Devrait être rare/absent dans PerfectLabyrinthe
                    case VIDE, CHEMIN -> gc.setFill(Color.WHITE);
                    case SORTIE -> gc.setFill(Color.GREEN);
                    case JOUEUR -> gc.setFill(Color.BLUE);
                }

                gc.fillRect(j * cellW, i * cellH, cellW, cellH);
            }
        }
    }
    
    /**
     * Nouvelle méthode de dessin pour les Labyrinthes Parfaits (Wall-based).
     * Utilise des objets Line pour représenter les murs minces.
     */
    // Dans view.NiveauLibre.java

// Dans view.NiveauLibre.java

private void dessinerLabyrintheParfait(PerfectLabyrinthe lab, double cellSize) {
    
    grid.getChildren().clear(); 

    int hauteur = lab.getHauteur();
    int largeur = lab.getLargeur();
    
    // Le Pane drawingPane est le conteneur du labyrinthe
    Pane drawingPane = new Pane();
    drawingPane.setPrefSize(largeur * cellSize, hauteur * cellSize);
    
    Color couleurMur = fondFonceActive ? Color.WHITE : Color.BLACK;
    Color couleurChemin = fondFonceActive ? Color.DARKGRAY : Color.WHITE;
    double wallThickness = 3.0; // Augmenter l'épaisseur pour ressembler à l'image
    int rayon = 3; 

    // 1. Trouver la position du joueur 
    int joueurX = -1, joueurY = -1;
    for (int a = 0; a < hauteur; a++) {
        for (int b = 0; b < largeur; b++) {
            if (lab.getCell(a, b).getType() == CellType.JOUEUR) {
                joueurX = a;
                joueurY = b;
                break;
            }
        }
        if (joueurX != -1) break;
    }
    
    // 2. Dessiner le FOND UNIFORME de toute la grille (chemin)
    Rectangle fondGrille = new Rectangle(largeur * cellSize, hauteur * cellSize, couleurChemin);
    drawingPane.getChildren().add(fondGrille);

    // 3. Dessiner les CELLULES, JEU ET MURS
    for (int i = 0; i < hauteur; i++) {
        for (int j = 0; j < largeur; j++) {
            
            Cells c = lab.getCell(i, j);
            double x = j * cellSize;
            double y = i * cellSize;
            
            // --- A. GESTION DE LA VUE LIMITÉE ---
            boolean isVisible = true;
            if (vueLimitee) {
                int dist = Math.abs(i - joueurX) + Math.abs(j - joueurY);
                if (dist > rayon) {
                    isVisible = false;
                    Rectangle obscur = new Rectangle(cellSize, cellSize, Color.BLACK);
                    obscur.setLayoutX(x);
                    obscur.setLayoutY(y);
                    drawingPane.getChildren().add(obscur);
                    continue; 
                }
            }
            
            // --- B. DESSIN DU JOUEUR/SORTIE (PAR-DESSUS LE FOND) ---
            if (c.getType() == CellType.JOUEUR) {
                ImageView joueurView = new ImageView(joueurImg);
                joueurView.setFitWidth(cellSize);
                joueurView.setFitHeight(cellSize);
                joueurView.setLayoutX(x);
                joueurView.setLayoutY(y);
                drawingPane.getChildren().add(joueurView);
            } else if (c.getType() == CellType.SORTIE) {
                ImageView sortieView = new ImageView(sortieImg);
                sortieView.setFitWidth(cellSize);
                sortieView.setFitHeight(cellSize);
                sortieView.setLayoutX(x);
                sortieView.setLayoutY(y);
                drawingPane.getChildren().add(sortieView);
            }
            
            // --- C. DESSIN DES MURS MINCES (LIGNES) ---
            
            // Mur à DROITE de la cellule (colonne j+1)
            if (j < largeur - 1 && lab.getMurVerticaux()[i][j]) {
                Line mur = new Line(x + cellSize, y, x + cellSize, y + cellSize);
                mur.setStroke(couleurMur);
                mur.setStrokeWidth(wallThickness);
                drawingPane.getChildren().add(mur);
            }
            
            // Mur en BAS de la cellule (ligne i+1)
            if (i < hauteur - 1 && lab.getMurHorizontaux()[i][j]) {
                Line mur = new Line(x, y + cellSize, x + cellSize, y + cellSize);
                mur.setStroke(couleurMur);
                mur.setStrokeWidth(wallThickness);
                drawingPane.getChildren().add(mur);
            }
            
            // --- D. DESSIN DES COINS (pour assurer la continuité des murs) ---
            // Les coins sont essentiels pour relier les segments de murs
            if (i < hauteur - 1 && j < largeur - 1) {
                if (lab.getMurVerticaux()[i][j] || lab.getMurHorizontaux()[i][j] ||
                    lab.getMurVerticaux()[i][j+1] || lab.getMurHorizontaux()[i+1][j]) { // Vérifier les 4 murs adjacents au coin
                    Rectangle coin = new Rectangle(wallThickness, wallThickness, couleurMur);
                    coin.setLayoutX(x + cellSize - wallThickness / 2);
                    coin.setLayoutY(y + cellSize - wallThickness / 2);
                    drawingPane.getChildren().add(coin);
                }
            }
        }
    }
    
    // 4. Dessiner le cadre extérieur (contour de la grille)
    Rectangle cadre = new Rectangle(largeur * cellSize, hauteur * cellSize);
    cadre.setFill(Color.TRANSPARENT);
    cadre.setStroke(couleurMur);
    cadre.setStrokeWidth(wallThickness); // Épaisseur normale pour le cadre
    drawingPane.getChildren().add(cadre);

    // 5. Ajouter le pane de dessin à la grille principale
    grid.add(drawingPane, 0, 0);
} 


    // MÉTHODE UPDATE MODIFIÉE
    @Override
    public void update(Labyrinthe lab) {

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        // Calcul de la taille de cellule (identique pour les deux modes)
        double margin = 40; 
        double availableWidth = SCREEN_WIDTH - margin;
        double availableHeight = SCREEN_HEIGHT - margin - 300;
        double cellWidth = availableWidth / largeur;
        double cellHeight = availableHeight / hauteur;
        double cellSize = Math.min(cellWidth, cellHeight); 

        
        if (lab instanceof PerfectLabyrinthe perfectLab) {
            dessinerLabyrintheParfait(perfectLab, cellSize);
        } else {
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
        afficheMiniMap(lab); // Affiche la minimap
    }

}

}