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
import model.LabyrintheObservateur;

public class NiveauLibre implements LabyrintheObservateur {

    private final Labyrinthe labyrinthe;
    private final GameController controller;
    private GridPane grid;
    private Stage stage;
    private Scene menuScene;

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

        Scene scene = new Scene(vBox, 1920, 1000);

        scene.setOnKeyPressed(this::handleKeyPress);

        return scene;
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Rectangle rect = new Rectangle(40, 40);
                Cells c = lab.getCell(i, j);

                switch (c.getType()) {
                    case JOUEUR -> rect.setFill(Color.BLUE);
                    case SORTIE -> rect.setFill(Color.GREEN);
                    case CHEMIN -> rect.setFill(Color.LIGHTGRAY);
                    case MUR -> rect.setFill(Color.BLACK);
                    case VIDE -> rect.setFill(Color.LIGHTGRAY);
                    default -> rect.setFill(Color.LIGHTGRAY);
                }

                grid.add(rect, j, i);
            }
        }
    }


    // Gestionnaire des touches clavier
    private void handleKeyPress(KeyEvent event) {
        KeyCode direction = null;
        System.out.println("Touche pressée : " + event.getCode()); // Test de débug

        switch (event.getCode()) {

            case UP, Z -> direction = KeyCode.UP;
            case DOWN, S -> direction = KeyCode.DOWN;
            case LEFT, Q -> direction = KeyCode.LEFT;
            case RIGHT, D -> direction = KeyCode.RIGHT;
            default -> {
                return;
            }
        }

        if (direction != null) {
            try {
                controller.deplacerJoueur(direction);
            } catch (IllegalArgumentException e) {
                // Ignore l'erreur, le mouvement est juste annulé.
            }
        }
    }
}