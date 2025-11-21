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

public class Niveau6 implements LabyrintheObservateur {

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
        Niveau6 n6 = new Niveau6(stage, menuScene, lab, controller);
        return n6.createScene();
    }

    public Niveau6(Stage stage, Scene menuScene, Labyrinthe lab, GameController ctrl) {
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


    private void afficheMurMiniMap(Labyrinthe lab) {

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
                    default -> gc.setFill(Color.WHITE);
                }
                gc.fillRect(j * cellW, i * cellH, cellW, cellH);
            }
        }
    }

    @Override
    public void update(Labyrinthe lab) {

        visionGrid.getChildren().clear();
        int h = lab.getHauteur();
        int w = lab.getLargeur();
        int px = -1, py = -1;

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (lab.getCell(i, j).getType() == CellType.JOUEUR) {
                    px = i;
                    py = j;
                }
            }
        }

        double cellSize = 120;
        
        for (int dy = -2; dy <= 2; dy++) {
            for (int dx = -2; dx <= 2; dx++) {
                int cx = px + dy;
                int cy = py + dx;
                ImageView img;

                if (cx < 0 || cy < 0 || cx >= h || cy >= w) {
                    img = new ImageView(murImg);
                } else {
                    Cells c = lab.getCell(cx, cy);
                    switch (c.getType()) {
                        case JOUEUR -> img = new ImageView(joueurImg);
                        case SORTIE -> img = new ImageView(sortieImg);
                        case MUR -> img = new ImageView(murImg);
                        case VIDE, CHEMIN -> img = new ImageView(videImg);
                        default -> img = new ImageView(videImg);
                    }
                }
                img.setFitWidth(cellSize);
                img.setFitHeight(cellSize);
                visionGrid.add(img, dx + 2, dy + 2);
            }
        }
        afficheMurMiniMap(lab);
    }
}
