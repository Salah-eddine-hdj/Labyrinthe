

package controller;

import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Etape1;
import model.Labyrinthe;
import model.NiveauConfiguration;
import view.Niveau1; 

public class GestionnaireHistoire {

    
    public static String niveauActuel = "FACILE"; 
    private static final Etape1 USINE_ETAPE_1 = new Etape1(); 

   
    public static void passerAuNiveauSuivant(Stage primaryStage, Scene menuScene) {
        
        String prochainNiveau = getProchainNiveau(niveauActuel);
        
        if (prochainNiveau.equals("FIN_ETAPE_1")) {
            System.out.println("--- Étape 1 terminée ! ---");
            
            primaryStage.setScene(menuScene); 
            return;
        }

        niveauActuel = prochainNiveau;
        System.out.println("Progression réussie ! Niveau débloqué : " + niveauActuel);
        
        NiveauConfiguration config = USINE_ETAPE_1.getConfig(niveauActuel);

        Labyrinthe nouveauLabyrinthe = new Labyrinthe(
            config.getLargeur(), 
            config.getHauteur(), 
            config.getPourcentageMur()
        );
        
        GameController nouveauController = new GameController(nouveauLabyrinthe, primaryStage, menuScene, true);
        nouveauController.demarerPartie();

        primaryStage.setScene(Niveau1.getScene(primaryStage, menuScene, nouveauLabyrinthe, nouveauController));
    }

    private static String getProchainNiveau(String actuel) {
        return switch (actuel) {
            case "FACILE" -> "MOYEN";
            case "MOYEN" -> "DIFFICILE";
            case "DIFFICILE" -> "FIN_ETAPE_1";
            default -> "FACILE"; 
        };
    }
}