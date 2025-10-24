

package controller;

import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Etape1;
import model.Labyrinthe;
import model.NiveauConfiguration;
import view.Niveau1; 
import model.Etape2;

public class GestionnaireHistoire {

    public static String niveauActuel = "FACILE"; 
    
    public static int etapeActuelle = 1; 
    
    private static final Etape1 USINE_ETAPE_1 = new Etape1(); 
    private static final Etape2 USINE_ETAPE_2 = new Etape2(); 
    
   
    public static void passerAuNiveauSuivant(Stage primaryStage, Scene menuScene) {
        
        String prochainNiveau = getProchainNiveau(niveauActuel);
        
        if (prochainNiveau.equals("FIN_ETAPE_1")) {


            if (etapeActuelle == 1) {
                etapeActuelle = 2; 
                niveauActuel = "FACILE"; 
                } else if (etapeActuelle == 2) {
                    primaryStage.setScene(menuScene); 
                    return;
            }
            
        }else {
            niveauActuel = prochainNiveau;
        }

        
        NiveauConfiguration config ;

        if (etapeActuelle == 1) {
            config = USINE_ETAPE_1.getConfig(niveauActuel);
        } else if (etapeActuelle == 2) {
             config = USINE_ETAPE_2.getConfig(niveauActuel);
        } else {
            //Etape3;
            return;
        }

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