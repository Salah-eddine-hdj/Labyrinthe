
package controller;

import javafx.stage.Stage;

import java.lang.reflect.Array;
import java.util.ArrayList;

import javafx.scene.Scene;
import model.Labyrinthe;
import model.EtapeModel.NiveauConfiguration;
import view.Niveau1;

import model.EtapeModel.History;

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

        NiveauConfiguration nextLevel = this.history.getCurrentLevelConfig();
        Labyrinthe nouveauLabyrinthe = new Labyrinthe(
                nextLevel.getLargeur(),
                nextLevel.getHauteur(),
                nextLevel.getPourcentageMur());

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
}