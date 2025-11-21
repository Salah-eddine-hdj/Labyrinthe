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
import model.labyrinthe.PerfectLabyrinthe;
import view.LabyrintheObservateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.scene.CacheHint;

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
    private final int MINIMAP_SIZE = 200; 

    private boolean fondFonceActive = false;
    
    // Chargement des images
    Image joueurImg = new Image(getClass().getResourceAsStream("/ressources/R2D2.png"));
    Image sortieImg = new Image(getClass().getResourceAsStream("/ressources/yoda.png"));
    Image videImg = new Image(getClass().getResourceAsStream("/ressources/fond.png"));
    Image murImg = new Image(getClass().getResourceAsStream("/ressources/TIE_Fighter.png"));
    Image murImg2 = new Image(getClass().getResourceAsStream("/ressources/etoile_noire.png"));
    Image murImg3 = new Image(getClass().getResourceAsStream("/ressources/faucon_millenium.png"));

    public static Scene getScene(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        NiveauLibre niveauLibre = new NiveauLibre(primaryStage, previousScene, lab, ctrl, vueLimitee);
        return niveauLibre.createScene();
    }

    public NiveauLibre(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl, boolean vueLimitee) {
        this.stage = primaryStage;
        this.menuScene = previousScene;
        this.labyrinthe = lab;
        this.controller = ctrl;
        this.vueLimitee = vueLimitee;
        this.labyrinthe.ajouterObservateur(this);
        this.minimap = new Canvas(MINIMAP_SIZE, MINIMAP_SIZE);
        this.minimapPane = new StackPane(minimap);
        minimapPane.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-border-color: #00eaff; -fx-border-width: 1px;");
        if (this.controller != null) {
            this.controller.setView(this);
        }
    }

    public Scene createScene() {
        VBox vBoxInfomationsJeux = new VBox(15);
        VBox vBoxGlobale = new VBox(10);
        HBox hBoxControles = new HBox(30);
        HBox hBoxEnBas = new HBox(20);
        
        this.grid = new GridPane();
        grid.setAlignment(javafx.geometry.Pos.CENTER);
        
        grid.setCache(true);
        grid.setCacheHint(CacheHint.SPEED); 
        
        vBoxGlobale.setStyle("-fx-background-color: black;"); 
        
        Label description = new Label("Utilisez les touches fléchées pour déplacer R2D2 jusqu'à Yoda !");
        description.setAlignment(javafx.geometry.Pos.CENTER);
        description.setTextFill(Color.web("#f5d86f")); 
        description.setMaxWidth(Double.MAX_VALUE);

        update(labyrinthe);

        CheckBox checkboxFond = new CheckBox("Mode daltonien");
        checkboxFond.getStyleClass().add("radio-button");
        checkboxFond.selectedProperty().addListener((obs, oldValue, newValue) -> {
            fondFonceActive = newValue;
            update(labyrinthe); 
        });

        Button retourBtn = new Button("Retour");
        retourBtn.getStyleClass().add("quitter-button");
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });
        
        hBoxControles.setAlignment(javafx.geometry.Pos.CENTER);
        hBoxControles.getChildren().addAll(checkboxFond, retourBtn);

        vBoxInfomationsJeux.setAlignment(javafx.geometry.Pos.CENTER);
        vBoxInfomationsJeux.getChildren().addAll(description, hBoxControles);
        
        vBoxInfomationsJeux.getStyleClass().add("menu-vbox");
        vBoxInfomationsJeux.setStyle("-fx-padding: 15px 50px;"); 

        hBoxEnBas.setAlignment(javafx.geometry.Pos.CENTER);
        hBoxEnBas.getChildren().addAll(vBoxInfomationsJeux, minimapPane);

        vBoxGlobale.setAlignment(javafx.geometry.Pos.CENTER);
        vBoxGlobale.getChildren().addAll(grid, hBoxEnBas);

        Scene scene = new Scene(vBoxGlobale, SCREEN_WIDTH, SCREEN_HEIGHT);
        scene.getStylesheets().add(NiveauLibre.class.getResource("/ressources/starwars.css").toExternalForm());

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
    
    // --- NOUVELLE MÉTHODE D'AIDE pour le dessin du joueur/sortie ---
    private StackPane createCharacterView(CellType type, double cellSize) {
        StackPane cellPane = new StackPane();
        cellPane.setPrefSize(cellSize, cellSize);
        cellPane.setMinSize(cellSize, cellSize);
        cellPane.setMaxSize(cellSize, cellSize);
        
        // Fond coloré pour le mode daltonien
        if (fondFonceActive) {
            Color fondColor = (type == CellType.JOUEUR) ? Color.BLUE : Color.GREEN;
            Rectangle fond = new Rectangle(cellSize, cellSize, fondColor);
            cellPane.getChildren().add(fond);
        }
        
        // Ajouter l'image
        Image img = (type == CellType.JOUEUR) ? joueurImg : sortieImg;
        if (img != null && !img.isError()) {
            ImageView imgView = new ImageView(img);
            imgView.setFitWidth(cellSize * 0.9);
            imgView.setFitHeight(cellSize * 0.9);
            imgView.setPreserveRatio(true);
            cellPane.getChildren().add(imgView);
        }
        
        return cellPane;
    }


    private void dessinerLabyrintheParfait(PerfectLabyrinthe lab, double cellSize) {
        
        grid.getChildren().clear(); 

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();
        
        StackPane drawingPane = new StackPane();
        drawingPane.setPrefSize(largeur * cellSize, hauteur * cellSize);
        drawingPane.setAlignment(javafx.geometry.Pos.TOP_LEFT);
        
        Color couleurMur = fondFonceActive ? Color.WHITE : Color.BLACK;
        Color couleurChemin = fondFonceActive ? Color.DARKGRAY : Color.WHITE;
        double wallThickness = 3.0; 
        int rayon = 3; 

        // 1. Trouver les positions du joueur et de la sortie via itération
        int joueurX = -1, joueurY = -1;
        int sortieX = -1, sortieY = -1; 
        
        for (int a = 0; a < hauteur; a++) {
            for (int b = 0; b < largeur; b++) {
                CellType type = lab.getCell(a, b).getType();
                if (type == CellType.JOUEUR) {
                    joueurX = a;
                    joueurY = b;
                } else if (type == CellType.SORTIE) {
                    sortieX = a;
                    sortieY = b;
                }
            }
        }
        
        // 2. Créer le Pane pour tout le dessin
        Pane contentPane = new Pane();
        contentPane.setPrefSize(largeur * cellSize, hauteur * cellSize);
        
        // 2b. Dessiner le FOND UNIFORME de toute la grille (chemin)
        Rectangle fondGrille = new Rectangle(largeur * cellSize, hauteur * cellSize, couleurChemin);
        contentPane.getChildren().add(fondGrille);

        // 3. D'abord, dessiner les zones obscures pour la vue limitée (si activée)
        if (vueLimitee) {
            for (int i = 0; i < hauteur; i++) {
                for (int j = 0; j < largeur; j++) {
                    double x = j * cellSize;
                    double y = i * cellSize;
                    
                    int dist = Math.abs(i - joueurX) + Math.abs(j - joueurY);
                    if (dist > rayon) {
                        Rectangle obscur = new Rectangle(cellSize, cellSize, Color.BLACK);
                        obscur.setLayoutX(x);
                        obscur.setLayoutY(y);
                        contentPane.getChildren().add(obscur);
                    }
                }
            }
        }
        
        // 4. Dessiner les MURS par-dessus les zones visibles
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                
                double x = j * cellSize;
                double y = i * cellSize;
                
                // Ignorer les zones obscures pour les murs (ils sont déjà noirs)
                if (vueLimitee) {
                    int dist = Math.abs(i - joueurX) + Math.abs(j - joueurY);
                    if (dist > rayon) {
                        continue; 
                    }
                }
                
                // --- DESSIN DES MURS MINCES (LIGNES) ---
                
                // Mur à DROITE de la cellule (colonne j+1)
                if (j < largeur - 1 && lab.getMurVerticaux()[i][j]) {
                    Line mur = new Line(x + cellSize, y, x + cellSize, y + cellSize);
                    mur.setStroke(couleurMur);
                    mur.setStrokeWidth(wallThickness);
                    contentPane.getChildren().add(mur);
                }
                
                // Mur en BAS de la cellule (ligne i+1)
                if (i < hauteur - 1 && lab.getMurHorizontaux()[i][j]) {
                    Line mur = new Line(x, y + cellSize, x + cellSize, y + cellSize);
                    mur.setStroke(couleurMur);
                    mur.setStrokeWidth(wallThickness);
                    contentPane.getChildren().add(mur);
                }
                
                // --- DESSIN DES COINS (Jonctions) ---
                if (i < hauteur - 1 && j < largeur - 1) {
                    if (lab.getMurVerticaux()[i][j] || lab.getMurHorizontaux()[i][j]) { 
                        Rectangle coin = new Rectangle(wallThickness, wallThickness, couleurMur);
                        coin.setLayoutX(x + cellSize - wallThickness / 2);
                        coin.setLayoutY(y + cellSize - wallThickness / 2);
                        contentPane.getChildren().add(coin);
                    }
                }
            }
        }
        
        // 5. Dessiner le cadre extérieur (contour de la grille)
        Rectangle cadre = new Rectangle(largeur * cellSize, hauteur * cellSize);
        cadre.setFill(Color.TRANSPARENT);
        cadre.setStroke(couleurMur);
        cadre.setStrokeWidth(wallThickness); 
        contentPane.getChildren().add(cadre);
        
        // ====================================================================
        // === 6. AJOUT FINAL : DESSIN DU JOUEUR ET DE LA SORTIE PAR-DESSUS ===
        // ====================================================================
        
        // A. Dessiner la SORTIE (YODA)
        if (sortieX != -1 && sortieY != -1) {
            double xSortie = sortieY * cellSize;
            double ySortie = sortieX * cellSize;
            
            boolean sortieVisible = true;
            if (vueLimitee) {
                int dist = Math.abs(sortieX - joueurX) + Math.abs(sortieY - joueurY);
                if (dist > rayon) { 
                    sortieVisible = false;
                }
            }
            
            if (sortieVisible) {
                StackPane sortieCell = createCharacterView(CellType.SORTIE, cellSize);
                sortieCell.setLayoutX(xSortie);
                sortieCell.setLayoutY(ySortie);
                contentPane.getChildren().add(sortieCell);
            }
        }

        // B. Dessiner le JOUEUR (R2D2) - TOUJOURS VISIBLE
        if (joueurX != -1 && joueurY != -1) {
            double xJoueur = joueurY * cellSize;
            double yJoueur = joueurX * cellSize;
            
            StackPane joueurCell = createCharacterView(CellType.JOUEUR, cellSize);
            joueurCell.setLayoutX(xJoueur);
            joueurCell.setLayoutY(yJoueur);
            contentPane.getChildren().add(joueurCell);
        }

        // 7. Ajouter le contentPane au drawingPane principal
        drawingPane.getChildren().add(contentPane);
        grid.add(drawingPane, 0, 0);
        
        // Afficher la minimap pour le labyrinthe parfait
        afficheMiniMap(lab);
    } 


    @Override
    public void update(Labyrinthe lab) {

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        double margin = 40; 
        double availableWidth = SCREEN_WIDTH - margin;
        double availableHeight = SCREEN_HEIGHT - margin - 300;
        double cellWidth = availableWidth / largeur;
        double cellHeight = availableHeight / hauteur;
        double cellSize = Math.min(cellWidth, cellHeight); 

        
        if (lab instanceof PerfectLabyrinthe perfectLab) {
            dessinerLabyrintheParfait(perfectLab, cellSize);
        } else {
            // Logique du labyrinthe aléatoire/standard (avec murs épais)
            grid.getChildren().clear(); 
            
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

                    if (casesMarquees[i][j])
                        continue;

                    Cells c = lab.getCell(i, j);
                    ImageView imgView = null;

                    switch (c.getType()) {
                        case JOUEUR -> {
                            StackPane joueurCell = createCharacterView(CellType.JOUEUR, cellSize);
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
                                casesMarquees[i][j] = casesMarquees[i + 1][j] = casesMarquees[i][j
                                        + 1] = casesMarquees[i + 1][j + 1] = true;
                            } else
                                imgView = new ImageView(murImg);
                        }
                        case SORTIE -> {
                            StackPane sortieCell = createCharacterView(CellType.SORTIE, cellSize);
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
}