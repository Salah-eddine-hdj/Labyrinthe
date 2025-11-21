package view;

import controller.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Cells;
import model.labyrinthe.CellType;
import model.labyrinthe.Labyrinthe;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Niveau5 implements LabyrintheObservateur {

    private final Labyrinthe labyrinthe;
    private final GameController controller;

    private GridPane visionGrid;    // Vision limitée 3x3
    private Canvas minimap;         // Mini-map
    private Pane minimapPane;       // Conteneur mini-map

    private Stage stage;
    private Scene menuScene;

    private final static int SCREEN_WIDTH = 1920;
    private final static int SCREEN_HEIGHT = 1080;
    private final int MINIMAP_SIZE = 200;

    Image joueurImg = new Image(getClass().getResourceAsStream("/ressources/R2D2.png"));
    Image sortieImg = new Image(getClass().getResourceAsStream("/ressources/yoda.png"));
    Image videImg = new Image(getClass().getResourceAsStream("/ressources/fond.png"));
    Image murImg = new Image(getClass().getResourceAsStream("/ressources/TIE_Fighter.png"));

    public static Scene getScene(Stage stage, Scene menuScene, Labyrinthe lab, GameController controller) {
        Niveau5 n5 = new Niveau5(stage, menuScene, lab, controller);
        return n5.createScene();
    }

    public Niveau5(Stage stage, Scene menuScene, Labyrinthe lab, GameController ctrl) {
        this.stage = stage;
        this.menuScene = menuScene;
        this.labyrinthe = lab;
        this.controller = ctrl;

        this.labyrinthe.ajouterObservateur(this);

        minimap = new Canvas(MINIMAP_SIZE, MINIMAP_SIZE);
        minimapPane = new StackPane(minimap);
        minimapPane.setStyle("-fx-background-color: rgba(0,0,0,0.6); -fx-padding: 5;");
    }

    public Scene createScene() {

    BorderPane root = new BorderPane();
    visionGrid = new GridPane();
    update(labyrinthe);

    HBox visionBox = new HBox(visionGrid);
    visionBox.setAlignment(javafx.geometry.Pos.CENTER);
    visionBox.setStyle("-fx-padding: 10;");

    Button retourBtn = new Button("Retour");
    retourBtn.setOnAction(e -> {
        labyrinthe.supprimerObservateur(this);
        stage.setScene(menuScene);
    });

    VBox bottomBox = new VBox(retourBtn);
    bottomBox.setSpacing(20);
    bottomBox.setStyle("-fx-padding: 10;");

    VBox rightBox = new VBox(minimapPane);
    rightBox.setStyle("-fx-padding: 20;");
    rightBox.setAlignment(javafx.geometry.Pos.BOTTOM_RIGHT);

    root.setCenter(visionBox);
    root.setBottom(bottomBox);
    root.setRight(rightBox);

    Scene scene = new Scene(root, SCREEN_WIDTH, SCREEN_HEIGHT);
    scene.setOnKeyPressed(controller::handleKeyPress);

    return scene;
}

    @Override
    public void update(Labyrinthe lab) {
        visionGrid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();
        
        int cellSize = Math.min(800 / hauteur, 800 / largeur);

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                ImageView img;
                Cells c = lab.getCell(i, j);

                switch (c.getType()) {
                        case JOUEUR -> img = new ImageView(joueurImg);
                        case SORTIE -> img = new ImageView(sortieImg);
                        case MUR -> img = new ImageView(murImg);
                        case VIDE, CHEMIN -> img = new ImageView(videImg);
                        default -> img = new ImageView(videImg);
                    }

                    img.setFitWidth(cellSize);
                    img.setFitHeight(cellSize);
                    visionGrid.add(img, j, i);
            }
        }
    }
}
