/*import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Supposons que votre classe contenant gererSortie s'appelle "GameController"
// et que vos constantes sont définies quelque part (ici, on les définit dans la classe de test)

class GameControllerTest {

    // On doit définir les constantes pour que le test fonctionne
    // Mettez les vraies valeurs de votre application ici
    private static final double SIZE_INCREMENT = 1.2;
    private static final double MUR_DENSITY_INCREMENT = 1.1;

    // La classe qui contient la méthode à tester
    // (J'ai dû recréer une structure minimale pour l'exemple)
    class GameController {
        Labyrinthe labyrinthe;
        Observateur view; // Supposons qu'Observateur est une interface

        public void gererSortie(Labyrinthe lab) {
            // ... (votre code ici) ...
            // J'utilise les constantes définies ci-dessus
            Labyrinthe nouveauLab = new Labyrinthe((int) (lab.getLargeur() * SIZE_INCREMENT),
                    (int) (lab.getHauteur() * SIZE_INCREMENT),
                    (lab.getPourcentMur() * MUR_DENSITY_INCREMENT));
            
            nouveauLab.generate(); // On suppose que cette méthode existe

            if (view != null) {
                lab.supprimerObservateur(view);
                nouveauLab.ajouterObservateur(view);
            }
            this.labyrinthe = nouveauLab;
            nouveauLab.notifierObservateurs(); // On suppose que cette méthode existe
        }
    }

    // --- LE TEST ---

    @Test
    void testGererSortie_CreeUnNouveauLabyrinthePlusGrand() {
        
        // --- ARRANGE (Préparation) ---
        
        // 1. Créer un labyrinthe initial
        Labyrinthe oldLab = new Labyrinthe(10, 10, 0.5);
        
        // 2. Créer le contrôleur et lui assigner le labyrinthe initial
        GameController controller = new GameController();
        controller.labyrinthe = oldLab;
        controller.view = null; // Test le plus simple : pas de vue à gérer

        // --- ACT (Action) ---
        
        // 3. Appeler la fonction à tester
        controller.gererSortie(oldLab);

        // --- ASSERT (Vérification) ---
        
        // 4. Récupérer le labyrinthe actuel du contrôleur
        Labyrinthe newLab = controller.labyrinthe;

        // 5. Vérifier que le labyrinthe du contrôleur n'est PLUS l'ancien
        assertNotSame(oldLab, newLab, "Le contrôleur doit avoir une nouvelle instance de labyrinthe.");

        // 6. Calculer les nouvelles dimensions attendues
        int expectedWidth = (int) (10 * SIZE_INCREMENT);   // 10 * 1.2 = 12
        int expectedHeight = (int) (10 * SIZE_INCREMENT);  // 10 * 1.2 = 12
        double expectedMur = 0.5 * MUR_DENSITY_INCREMENT; // 0.5 * 1.1 = 0.55

        // 7. Vérifier que le nouveau labyrinthe a les bonnes dimensions
        assertEquals(expectedWidth, newLab.getLargeur(), "La largeur du nouveau labyrinthe est incorrecte.");
        assertEquals(expectedHeight, newLab.getHauteur(), "La hauteur du nouveau labyrinthe est incorrecte.");
        assertEquals(expectedMur, newLab.getPourcentMur(), "Le pourcentage de mur du nouveau labyrinthe est incorrect.");
    }
}*/