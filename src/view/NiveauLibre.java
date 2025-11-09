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
        final Image murImg2 = new Image(getClass().getResource("/ressources/etoile_noire.png").toExternalForm());

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        double margin = 40; // marge autour du labyrinthe
        double availableWidth = SCREEN_WIDTH - margin;
        double availableHeight = SCREEN_HEIGHT - margin - 200; // laisse de la place en bas pour le bouton "Retour"
        double cellWidth = availableWidth / largeur;
        double cellHeight = availableHeight / hauteur;
        double cellSize = Math.min(cellWidth, cellHeight); // redimensionne les cases pour qu'elles soient carrées

        boolean[][] casesMarquees = new boolean[hauteur][largeur]; // marque les cases déjà utilisées

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {

                if (casesMarquees[i][j]) continue;

                Cells c = lab.getCell(i, j);
                ImageView imgView = null;

                switch (c.getType()) {
                    case JOUEUR -> imgView = new ImageView(joueurImg);
                    case MUR -> {
                        // Condition pour afficher l'etoile noire (2x2 murs)
                        if(i + 1 < hauteur && j + 1 < largeur &&
                        lab.getCell(i, j).getType() == CellType.MUR &&
                        lab.getCell(i + 1, j).getType() == CellType.MUR &&
                        lab.getCell(i, j + 1).getType() == CellType.MUR &&
                        lab.getCell(i + 1, j + 1).getType() == CellType.MUR &&
                        !casesMarquees[i][j] && !casesMarquees[i + 1][j] && !casesMarquees[i][j + 1] && !casesMarquees[i + 1][j + 1]) {
                            
                            ImageView etoileView = new ImageView(murImg2);
                            etoileView.setFitWidth(cellSize * 2);
                            etoileView.setFitHeight(cellSize * 2);
                            grid.add(etoileView, j, i, 2, 2);
                            casesMarquees[i][j] = casesMarquees[i + 1][j] = casesMarquees[i][j + 1] = casesMarquees[i + 1][j + 1] = true;
                        }
                    else imgView = new ImageView(murImg);
                    }
                    case SORTIE -> imgView = new ImageView(sortieImg);
                    case VIDE, CHEMIN -> imgView = new ImageView(videImg);
                    default -> {
                        Rectangle rect = new Rectangle(cellSize, cellSize);
                        rect.setFill(Color.BLACK);
                        grid.add(rect, j, i);
                    }
                }

                if (imgView != null) {
                    imgView.setFitWidth(cellSize);
                    imgView.setFitHeight(cellSize);
                    grid.add(imgView, j, i);
                    casesMarquees[i][j] = true;
                }
            }
        }
    }
}