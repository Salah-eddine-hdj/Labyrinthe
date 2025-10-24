

package controller;

import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Etape1;
import model.Labyrinthe;
import model.NiveauConfiguration;
import view.Niveau1;
import model.Etape2;
import java.util.Map;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;   
import javafx.geometry.Pos;


public class GestionnaireHistoire {

    public static String niveauActuel = "FACILE"; 
    
    public static int etapeActuelle = 1; 
    // Dans controller/GestionnaireHistoire.java

private static final Map<String, String> PROCHAIN_NIVEAU = Map.of(
    "FACILE", "MOYEN",
    "MOYEN", "DIFFICILE",
    "DIFFICILE", "FIN_ETAPE" 
);
    
    private static final Etape1 USINE_ETAPE_1 = new Etape1(); 
    private static final Etape2 USINE_ETAPE_2 = new Etape2(); 
    
   
    public static void passerAuNiveauSuivant(Stage primaryStage, Scene menuScene) {
        
        String messageVictoire;
        String prochainNiveau = PROCHAIN_NIVEAU.getOrDefault(niveauActuel, "FIN_ETAPE");

        if (prochainNiveau.equals("FIN_ETAPE")) {
            if (etapeActuelle == 1) {
                messageVictoire = "Étape 1 terminée ! Début Étape 2 (Facile) dans 3s...";
                etapeActuelle = 2; 
                niveauActuel = "FACILE"; 
            } else if (etapeActuelle == 2) {
                messageVictoire = "Progression Complète ! Retour au menu...";
                etapeActuelle = 3;
            } else {
                primaryStage.setScene(menuScene);
                return;
            }
        } else {
            niveauActuel = prochainNiveau;
            messageVictoire = "Niveau réussi ! Chargement du niveau " + prochainNiveau + " ...";
        }
        
        Scene transitionScene = creerEcranTransition(primaryStage, messageVictoire);
        primaryStage.setScene(transitionScene);

        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(event -> {
        chargerNouveauNiveau(primaryStage, menuScene); 
        });
        pause.play();
        
    }

    private static void chargerNouveauNiveau(Stage primaryStage, Scene menuScene) {
    
    if (etapeActuelle == 2 && niveauActuel.equals("FIN_ETAPE")) {
        System.out.println("--- Progression Histoire Complète ! ---");
        primaryStage.setScene(menuScene); 
        return;
    }

    NiveauConfiguration config;
    if (etapeActuelle == 1) {
         config = USINE_ETAPE_1.getConfig(niveauActuel);
    } else if (etapeActuelle == 2) {
         config = USINE_ETAPE_2.getConfig(niveauActuel);
    } else {
        System.err.println("Erreur: Étape non supportée. Retour au menu.");
        primaryStage.setScene(menuScene);
        return;
    }
    
    if (config == null) {
        primaryStage.setScene(menuScene);
        return;
    }

    Labyrinthe nouveauLabyrinthe = new Labyrinthe(
        config.getHauteur(), 
        config.getLargeur(), 
        config.getPourcentageMur()
    );
    
    GameController nouveauController = new GameController(nouveauLabyrinthe, primaryStage, menuScene, true);
    nouveauController.demarerPartie();

    primaryStage.setScene(view.Niveau1.getScene(primaryStage, menuScene, nouveauLabyrinthe, nouveauController));
}

    private static String getProchainNiveau(String actuel) {
        return switch (actuel) {
            case "FACILE" -> "MOYEN";
            case "MOYEN" -> "DIFFICILE";
            case "DIFFICILE" -> "FIN_ETAPE_1";
            default -> "FACILE"; 
        };
    }

        private static Scene creerEcranTransition(Stage primaryStage, String message) {
            Label label = new Label(message);
            label.setStyle("-fx-font-size: 28pt; -fx-text-fill: black;");
            
            VBox root = new VBox(50, label);
            root.setAlignment(Pos.CENTER);
            root.setStyle("-fx-background-color: #f5f5dc;");
            
            return new Scene(root, primaryStage.getWidth(), primaryStage.getHeight()); 
        
        }
}