package controller;

import java.security.Key;
import java.util.*;

import javafx.scene.input.KeyCode;
import model.*;
import view.*;

public class GameController {

    private Labyrinthe labyrinthe;

    public GameController(Labyrinthe labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public void demarerPartie() {
        labyrinthe.generate();
    }

    public void renitialiserPartie(int largeur, int hauteur, double murs) {
        this.labyrinthe = new Labyrinthe(largeur, hauteur, murs);
        labyrinthe.generate();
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

        if (nx < 0 || ny < 0 || nx >= labyrinthe.getHauteur() || ny >= labyrinthe.getLargeur())
            return;

        Cells cible = labyrinthe.getCell(nx, ny);

        System.out
                .println("Tentative de déplacement vers : (" + nx + ", " + ny + "). Accessible : " + cible.canAccess()); // test
                                                                                                                         // de
                                                                                                                         // débug;
        if (cible.canAccess()) {

            labyrinthe.getCell(joueurX, joueurY).setJoueur(false);
            cible.setJoueur(true);

            if (cible.isExit()) {
                // Le joueur a atteint la sortie (faudra faire un truc propre)
                System.out.println(" Le joueur a atteint la sortie !");
            }

            labyrinthe.ajouterObservateur(l -> {
            });
            labyrinthe.notifierObservateurs();

        }
    }

}
