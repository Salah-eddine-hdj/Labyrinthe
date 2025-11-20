
package controller;

import javafx.stage.Stage;

import javafx.scene.Scene;
import model.EtapeModel.NiveauConfiguration;
import model.labyrinthe.Labyrinthe;
import model.labyrinthe.PerfectLabyrinthe;
import view.Niveau1;

import model.EtapeModel.History;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class GestionnaireHistoire {
    public GameController gameController;
    private int niveauActuel = 0;

    public static int etapeActuelle = 0;

    public History history = new History();

    public GestionnaireHistoire(int niveauDepart) {
        this.niveauActuel = niveauDepart;
    }

    public void passerAuNiveauSuivant(Stage primaryStage, Scene menuScene, GameController currentController) {
        this.history.nextLevel();

        // back to menu
        if (this.history.isFinished()) {
            primaryStage.setScene(menuScene);
            // Reset de l histoire
            // this.history = new History();
            this.niveauActuel = 0;
            return;
        }

        this.niveauActuel = this.history.getCurrentLevel();
        Labyrinthe nouveauLabyrinthe;
        NiveauConfiguration nextLevel = this.history.getCurrentLevelConfig();
        if (this.history.getEtape(this.history.getCurrentEtapeIndex()).isPerfectLabyrinth()) {
            System.out.println("Labyrinthe parfait !");
            nouveauLabyrinthe = (Labyrinthe) (new PerfectLabyrinthe(
                    nextLevel.getLargeur(),
                    nextLevel.getHauteur()));
        } else {
            nouveauLabyrinthe = new Labyrinthe(
                    nextLevel.getLargeur(),
                    nextLevel.getHauteur(),
                    nextLevel.getPourcentageMur());
        }
        currentController.setLabyrinthe(nouveauLabyrinthe);
        currentController.demarerPartie();

        primaryStage.setScene(Niveau1.getScene(primaryStage, menuScene, nouveauLabyrinthe, currentController));
    }

    public String getNiveauActuelName() {
        return switch (this.niveauActuel) {
            case 0 -> "FACILE";
            case 1 -> "MOYEN";
            case 2 -> "DIFFICILE";
            default -> "FACILE";
        };
    }

    private static Scene creerEcranTransition(Stage primaryStage, String message) {
        Label label = new Label(message);
        label.setStyle("-fx-font-size: 28pt; -fx-text-fill: black;");

        VBox root = new VBox(50, label);
        // Pos.center jsp ca viens d'ou
        // root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5dc;");

        return new Scene(root, primaryStage.getWidth(), primaryStage.getHeight());

    }
}