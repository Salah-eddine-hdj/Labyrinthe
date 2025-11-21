package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import model.Cells;
import model.labyrinthe.Labyrinthe;
import model.labyrinthe.PerfectLabyrinthe;
import javafx.scene.Scene;
import view.LabyrintheObservateur;

public class GameController {
    private static final double MUR_DENSITY_INCREMENT = 1.07;
    private static final double SIZE_INCREMENT = 1.07;
    private Labyrinthe labyrinthe;
    private LabyrintheObservateur view;
    private boolean modeHistoire;
    private Stage primaryStage;
    private Scene menuScene;
    public GestionnaireHistoire gestionnaireHistoire;
    
    // CONSTRUCTEURS (Pas de changement nécessaire)
    public GameController(Labyrinthe labyrinthe, int niveauDepart) {
        this.gestionnaireHistoire = new GestionnaireHistoire(niveauDepart);
        this.labyrinthe = labyrinthe;
        this.modeHistoire = false;
        this.primaryStage = null;
        this.menuScene = null;
    }

    public GameController(Labyrinthe labyrinthe, Stage primaryStage, Scene menuScene, boolean modeHistoire,
            int niveauDepart) {
        this(labyrinthe, niveauDepart);
        this.primaryStage = primaryStage;
        this.menuScene = menuScene;
        this.modeHistoire = modeHistoire;
    }

    // GETTERS & SETTERS (Pas de changement nécessaire)
    public void setLabyrinthe(Labyrinthe labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public void setView(LabyrintheObservateur view) {
        this.view = view;
    }

    public model.labyrinthe.Labyrinthe getLabyrinthe() {
        return this.labyrinthe;
    }

    public void demarerPartie() {
        labyrinthe.generate();
    }

    public void renitialiserPartie(int largeur, int hauteur, double murs) {
        // NOTE: Si vous réinitialisez en Mode Libre, vous devriez vérifier le type actuel
        // Si vous utilisez Labyrinthe pour les deux, ça devrait aller.
        this.labyrinthe = new Labyrinthe(largeur, hauteur, murs);
        labyrinthe.generate();
    }

    public void gererVictoireHistoire() {
        if (this.modeHistoire && this.primaryStage != null && this.gestionnaireHistoire != null) {
            gestionnaireHistoire.passerAuNiveauSuivant(this.primaryStage, this.menuScene, this);
        }
    }

public void gererSortie(Labyrinthe lab) {
    
    int largeurActuelle = lab.getLargeur();
    int hauteurActuelle = lab.getHauteur();
    
    Labyrinthe nouveauLab;

    if (lab instanceof PerfectLabyrinthe perfectLab) {
        
        int distanceMinimale = perfectLab.getDistanceMinimale();
        
        nouveauLab = new PerfectLabyrinthe(largeurActuelle, hauteurActuelle, distanceMinimale);

    } else {
        
        int nouvelleLargeur = (int) (largeurActuelle * SIZE_INCREMENT);
        int nouvelleHauteur = (int) (hauteurActuelle * SIZE_INCREMENT);
        double nouveauPourcentMur = lab.getPourcentMur() * MUR_DENSITY_INCREMENT;
        
        nouveauLab = new Labyrinthe(nouvelleLargeur, nouvelleHauteur, nouveauPourcentMur);
        nouveauLab.generate();
    }

    if (view != null) {
        lab.supprimerObservateur(view);
        nouveauLab.ajouterObservateur(view);
    }
    this.labyrinthe = nouveauLab;
    nouveauLab.notifierObservateurs();
}

    /**
     * Vérifie si le joueur peut se déplacer de (ligneActu, colActu) vers (ligneDest, colDest).
     * Gère la logique des murs en fonction du type de labyrinthe.
     */
    public boolean peutDeplacer(int ligneActu, int colActu, int ligneDest, int colDest) {
        
        // 1. Vérification des limites de la grille (doit être fait avant de vérifier les murs)
        if (ligneDest < 0 || colDest < 0 || ligneDest >= labyrinthe.getHauteur() || colDest >= labyrinthe.getLargeur()) {
            return false;
        }

        // 2. Vérification de la logique spécifique au type de labyrinthe
        if (labyrinthe instanceof PerfectLabyrinthe perfectLab) {
            
            // Le déplacement se fait-il d'une seule case? (Horizontal ou Vertical)
            if (Math.abs(ligneActu - ligneDest) + Math.abs(colActu - colDest) != 1) {
                return false; 
            }

            // Déplacement Horizontal (changement de colonne)
            if (ligneActu == ligneDest) {
                // On vérifie le mur vertical situé entre les deux colonnes.
                int cMin = Math.min(colActu, colDest);
                // ASSUMPTION: PerfectLabyrinthe a des méthodes publiques getMurVerticaux()
                return !perfectLab.getMurVerticaux()[ligneActu][cMin]; 
            }
            
            // Déplacement Vertical (changement de ligne)
            else if (colActu == colDest) { 
                // On vérifie le mur horizontal situé entre les deux lignes.
                int lMin = Math.min(ligneActu, ligneDest);
                // ASSUMPTION: PerfectLabyrinthe a des méthodes publiques getMurHorizontaux()
                return !perfectLab.getMurHorizontaux()[lMin][colActu]; 
            }
            
            return false; // Mouvement diagonal
            
        } else {
            // Logique par défaut pour Labyrinthe Aléatoire (Cell-based: le mur est la cellule cible)
            Cells cible = labyrinthe.getCell(ligneDest, colDest);
            return cible.canAccess(); // La cellule cible elle-même est-elle un mur?
        }
    }


    /**
     * Déplace le joueur après avoir vérifié la validité du mouvement avec peutDeplacer.
     */
    public void deplacerJoueur(KeyCode direction) {
        int joueurLigne = -1;
        int joueurColonne = -1;

        // 1. Trouver la position actuelle du joueur
        for (int i = 0; i < labyrinthe.getHauteur(); i++) {
            for (int j = 0; j < labyrinthe.getLargeur(); j++) {
                if (labyrinthe.getCell(i, j).isJoueur()) {
                    joueurLigne = i;
                    joueurColonne = j;
                    break;
                }
            }
        }

        if (joueurLigne == -1) return;

        int nLigne = joueurLigne;
        int nColonne = joueurColonne;

        // 2. Déterminer la cellule de destination
        switch (direction) {
            case UP -> nLigne--;
            case DOWN -> nLigne++;
            case LEFT -> nColonne--;
            case RIGHT -> nColonne++;
            default -> throw new IllegalArgumentException("Direction de déplacement non valide : " + direction);
        }

        // 3. Vérification des murs et des limites
        if (!peutDeplacer(joueurLigne, joueurColonne, nLigne, nColonne)) {
            // Le mouvement est invalide (mur ou hors limite)
            return;
        }

        // 4. Exécution du mouvement
        Cells cible = labyrinthe.getCell(nLigne, nColonne);

        // Retirer le joueur de la cellule actuelle
        labyrinthe.getCell(joueurLigne, joueurColonne).setJoueur(false);

        if (cible.isExit()) {
            if (this.modeHistoire) {
                this.gererVictoireHistoire();
            } else {
                gererSortie(labyrinthe);
            }
        } else {
            // Placer le joueur dans la nouvelle position
            this.labyrinthe.setJoueurPosition(nLigne, nColonne);
        }

        // 5. Notifier la vue si nécessaire
        if (!this.modeHistoire || !cible.isExit()) {
            labyrinthe.notifierObservateurs();
        }
    }

    // Suppression de la méthode 'peutDeplacer' du bas, car elle est déplacée et corrigée.



    public void handleKeyPress(KeyEvent event) {
        KeyCode direction = null;
        System.out.println("Touche pressée : " + event.getCode()); // Test de débug

        switch (event.getCode()) {
            case Z -> direction = KeyCode.UP;
            case S -> direction = KeyCode.DOWN;
            case Q -> direction = KeyCode.LEFT;
            case D -> direction = KeyCode.RIGHT;
            case UP, DOWN, LEFT, RIGHT -> direction = event.getCode();
            default -> {
                return;
            }
        }

        if (direction != null) {
            try {
                this.deplacerJoueur(direction);
            } catch (IllegalArgumentException e) {
                // Ignore l'erreur, le mouvement est juste annulé.
            }
        }
    }
}
