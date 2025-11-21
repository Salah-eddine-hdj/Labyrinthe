package view;

import java.lang.reflect.Array;
import java.util.ArrayList;

import controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.EtapeModel.NiveauConfiguration;
import model.labyrinthe.Labyrinthe;
import view.Niveau1;
import controller.GestionnaireHistoire;

public class ModeHistoire {
    private static GestionnaireHistoire gestionnaireHistoire = new GestionnaireHistoire(0);
    public static GameController gameController;

    private static void lancerNiveau(Stage primaryStage, Scene menuScene) {

        NiveauConfiguration config = gestionnaireHistoire.history.getCurrentLevelConfig();

        if (config == null) {
            System.err.println("Erreur: Configuration de difficulté non trouvée");
            return;
        }

        Labyrinthe labyrinthe = new Labyrinthe(
                config.getHauteur(),
                config.getLargeur(),
                config.getPourcentageMur());

        ModeHistoire.gameController = new GameController(
                labyrinthe,
                primaryStage,
                menuScene,
                true,
                gestionnaireHistoire.history.getCurrentLevel());

        ModeHistoire.gameController.gestionnaireHistoire = gestionnaireHistoire;

        System.out.println("Configuration du niveau : " + config.getDifficulte() +
                " | Étape: " + (gestionnaireHistoire.history.getCurrentEtapeIndex() + 1) +
                " | Niveau: " + (gestionnaireHistoire.history.getCurrentLevel() + 1) +
                " | Taille : " + config.getLargeur() + "x" + config.getHauteur() +
                " | Pourcentage de murs : " + config.getPourcentageMur());
        ModeHistoire.gameController.demarerPartie();

        primaryStage.setScene(Niveau1.getScene(primaryStage, menuScene, labyrinthe,
                ModeHistoire.gameController));
    }

    public static Scene getScene(Stage primaryStage, Scene menuScene) {

        int etapeActuelle = gestionnaireHistoire.history.getCurrentEtapeIndex() + 1;
        int niveauActuel = gestionnaireHistoire.history.getCurrentLevel() + 1;

        Label titreLabel = new Label("Mode Histoire - Étape " + etapeActuelle + " - Niveau " + niveauActuel);

        // Button jouerBtn = new Button("Jouer");
        ArrayList<Button> niveauButtons = new ArrayList<>();
        int i = 0;
        while (gestionnaireHistoire.history.getEtape(i) != null
                && gestionnaireHistoire.history.getEtape(i).isFinish()) {
            Button niveauBtn = new Button("Étape " + (i + 1));
            final int index = i;
            niveauBtn.setOnAction(e -> {
                gestionnaireHistoire.history.setCurrentEtapeIndex(index);
                lancerNiveau(primaryStage, menuScene);
            });
            niveauButtons.add(niveauBtn);
            i++;
        }
        // level acutel pasfinis
        if (gestionnaireHistoire.history.getEtape(i) != null) {
            Button nextlvl = new Button("Étape " + (i + 1) + " (En cours)");
            final int idx = i;
            nextlvl.setOnAction(e -> {
                gestionnaireHistoire.history.setCurrentEtapeIndex(idx);
                lancerNiveau(primaryStage, menuScene);
            });
            niveauButtons.add(nextlvl);
            i++;
        }
        // add rest of etapes as locked
        while (gestionnaireHistoire.history.getEtape(i) != null) {
            Button niveauBtn = new Button("Étape " + (i + 1) + " (Verrouillé)");
            niveauBtn.setDisable(true);
            niveauButtons.add(niveauBtn);
            i++;
        }

        Button retourBtn = new Button("Retour au menu");

        VBox vbox = new VBox(30, titreLabel);
        vbox.getChildren().addAll(niveauButtons);
        vbox.getChildren().add(retourBtn);
        vbox.setAlignment(Pos.CENTER);


        // jouerBtn.setOnAction(e -> lancerNiveau(primaryStage, menuScene));

        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));
        

        return new Scene(vbox, 1920, 1000);
    }

    
}