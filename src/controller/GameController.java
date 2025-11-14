package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import model.*;
import model.labyrinthe.Labyrinthe;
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

    public GameController(Labyrinthe labyrinthe, int niveauDepart) {
        this.gestionnaireHistoire = new GestionnaireHistoire(niveauDepart);
        this.labyrinthe = labyrinthe;
        this.modeHistoire = false;
        this.primaryStage = null;
        this.menuScene = null;
    }

    public GameController(Labyrinthe labyrinthe, Stage primaryStage, Scene menuScene, boolean modeHistoire,
            int niveauDepart) {
        this.gestionnaireHistoire = new GestionnaireHistoire(niveauDepart);
        this.labyrinthe = labyrinthe;
        this.primaryStage = primaryStage;
        this.menuScene = menuScene;
        this.modeHistoire = modeHistoire;
    }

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
        this.labyrinthe = new Labyrinthe(largeur, hauteur, murs);
        labyrinthe.generate();
    }

    public void gererVictoireHistoire() {
        if (this.modeHistoire && this.primaryStage != null && this.gestionnaireHistoire != null) {
            // Passe au niveau suivant
            gestionnaireHistoire.passerAuNiveauSuivant(this.primaryStage, this.menuScene, this);
        }
    }

    public void gererSortie(Labyrinthe lab) {

        Labyrinthe nouveauLab = new Labyrinthe((int) (lab.getLargeur() * SIZE_INCREMENT),
                (int) (lab.getHauteur() * SIZE_INCREMENT),
                (lab.getPourcentMur() * MUR_DENSITY_INCREMENT));
        nouveauLab.generate();
        if (view != null) {
            lab.supprimerObservateur(view);
            nouveauLab.ajouterObservateur(view);
        }
        this.labyrinthe = nouveauLab;
        nouveauLab.notifierObservateurs();
    }

    public void deplacerJoueur(KeyCode direction) {
        int joueurX = -1;
        int joueurY = -1;

        for (int i = 0; i < labyrinthe.getHauteur(); i++) {
            for (int j = 0; j < labyrinthe.getLargeur(); j++) {
                if (labyrinthe.getCell(i, j).isJoueur()) {
                    joueurX = i;
                    joueurY = j;
                    break;
                }
            }
        }

        if (joueurX == -1)
            return;

        int nx = joueurX;
        int ny = joueurY;

        if (direction == KeyCode.UP) {
            nx--;
        } else if (direction == KeyCode.DOWN) {
            nx++;
        } else if (direction == KeyCode.LEFT) {
            ny--;
        } else if (direction == KeyCode.RIGHT) {
            ny++;
        } else {
            throw new IllegalArgumentException("Direction de déplacement non valide : " + direction);
        }

        // responsabilité du modèle de vérifier les limites
        if (nx < 0 || ny < 0 || nx >= labyrinthe.getHauteur() || ny >= labyrinthe.getLargeur())
            return;

        Cells cible = labyrinthe.getCell(nx, ny);

        System.out
                .println("Tentative de déplacement vers : (" + nx + ", " + ny + "). Accessible : " + cible.canAccess()); // test
                                                                                                                         // de

        // responsabilité du modèle de vérifier
        // débug;
        if (cible.canAccess()) {

            labyrinthe.getCell(joueurX, joueurY).setJoueur(false);

            if (cible.isExit()) {

                if (this.modeHistoire) {
                    this.gererVictoireHistoire();
                } else {
                    gererSortie(labyrinthe);

                }

            } else {
                this.labyrinthe.setJoueurPosition(nx, ny);
            }

            if (!this.modeHistoire || !cible.isExit()) {
                labyrinthe.notifierObservateurs();
            }

        }
    }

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
