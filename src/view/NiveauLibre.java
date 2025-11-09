package view;

import controller.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.Cells;
import model.Labyrinthe;
import view.LabyrintheObservateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.CellType;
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

    // Méthode Statique de Factory (appelée par ModeLibre)
    public static Scene getScene(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl) {
        NiveauLibre niveauLibre = new NiveauLibre(primaryStage, previousScene, lab, ctrl);
        return niveauLibre.createScene();
    }

    // Constructeur (reçoit le Modèle et le Contrôleur)
    public NiveauLibre(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl) {
        this.stage = primaryStage;
        this.menuScene = previousScene;
        this.labyrinthe = lab;
        this.controller = ctrl;
        this.labyrinthe.ajouterObservateur(this);
        if (this.controller != null) {
            this.controller.setView(this);
        }
    }

    // Méthode pour créer et configurer la scène
    public Scene createScene() {
        VBox vBox = new VBox(20);
        this.grid = new GridPane();

        update(labyrinthe);

        Button retourBtn = new Button("Retour");
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });

        vBox.getChildren().addAll(grid, retourBtn);

        Scene scene = new Scene(vBox, SCREEN_WIDTH, SCREEN_HEIGHT);

        scene.setOnKeyPressed(controller::handleKeyPress);

        return scene;
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        final Image joueurImg = new Image(getClass().getResource("/ressources/R2D2.png").toExternalForm());
        final Image sortieImg = new Image(getClass().getResource("/ressources/yoda.png").toExternalForm());
        final Image videImg = new Image(getClass().getResource("/ressources/fond.png").toExternalForm());
        final Image murImg = new Image(getClass().getResource("/ressources/TIE_Fighter.png").toExternalForm());

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();
        int cellHeight = (SCREEN_HEIGHT - (hauteur * 5)) / hauteur;
        int cellWidth = (SCREEN_WIDTH - (largeur * 5)) / largeur;
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Cells c = lab.getCell(i, j);

                if (c.getType() == CellType.JOUEUR) {
                    ImageView joueurView = new ImageView(joueurImg);
                    joueurView.setFitWidth(40);
                    joueurView.setFitHeight(40);
                    grid.add(joueurView, j, i);
                }
                else if (c.getType() == CellType.MUR) {
                    ImageView murView = new ImageView(murImg);
                    murView.setFitWidth(40);
                    murView.setFitHeight(40);
                    grid.add(murView, j, i);
                }
                else if (c.getType() == CellType.SORTIE) {
                    ImageView sortieView = new ImageView(sortieImg);
                    sortieView.setFitWidth(40);
                    sortieView.setFitHeight(40);
                    grid.add(sortieView, j, i);
                }
                else if (c.getType() == CellType.VIDE || c.getType() == CellType.CHEMIN) {
                    ImageView videView = new ImageView(videImg);
                    videView.setFitWidth(40);
                    videView.setFitHeight(40);
                    grid.add(videView, j, i);
                } else {
                    Rectangle rect = new Rectangle(40, 40);
                    rect.setFill(Color.BLACK);
                    grid.add(rect, j, i);
                }
            }
        }
    }
}