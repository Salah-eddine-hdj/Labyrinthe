package model.labyrinthe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

import model.Cells;

public class PerfectLabyrinthe {

    private int largeur;
    private int hauteur;

    private boolean[][] murVerticaux;
    private boolean[][] murHorizontaux;
    private Random rand = new Random();


    public PerfectLabyrinthe(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        for (int i = 0; i < hauteur; i++)
            Arrays.fill(murVerticaux[i], true);

        for (int i = 0; i < hauteur - 1; i++)
            Arrays.fill(murHorizontaux[i], true);

        generate();
    }



    private List<int[]> voisinsNonVisites(int ligne, int colonne, boolean[][] visite) {
        List<int[]> v = new ArrayList<>();

        if (ligne > 0 && !visite[ligne - 1][colonne])
            v.add(new int[]{ligne - 1, colonne});
        if (ligne < hauteur - 1 && !visite[ligne + 1][colonne])
            v.add(new int[]{ligne + 1, colonne});
        if (colonne > 0 && !visite[ligne][colonne - 1])
            v.add(new int[]{ligne, colonne - 1});
        if (colonne < largeur - 1 && !visite[ligne][colonne + 1])
            v.add(new int[]{ligne, colonne + 1});

        return v;
    }


    private void enleverMur(int l1, int c1, int l2, int c2) {
        if (l1 == l2) {
            murVerticaux[l1][Math.min(c1, c2)] = false;
        } else if (c1 == c2) {
            murHorizontaux[Math.min(l1, l2)][c1] = false;
        }
    }

    @Override
    public void generate() {
        int hauteur = this.getHauteur();
        int largeur = this.getLargeur();
        boolean[][] visite = new boolean[hauteur][largeur];
        Stack<Cells> pile = new Stack<>();
        int ligneDepart = (int) (Math.random() * hauteur);
        int colonneDepart = (int) (Math.random() * largeur);
        pile.push(super.getCell(ligneDepart, colonneDepart));
        visite[ligneDepart][colonneDepart] = true;
        while (!pile.isEmpty()) {
            Cells cell = pile.peek();
            int i = cell.x;
            int j = cell.y;
            List<Cells> voisinsNonVisites = new ArrayList<>();
            // voisin du haut
            if (i > 0 && !visite[i - 1][j]) {
                voisinsNonVisites.add(super.getCell(i - 1, j));
            }
            // voisin du bas
            if (i < hauteur - 1 && !visite[i + 1][j]) {
                voisinsNonVisites.add(super.getCell(i + 1, j));
            }
            // voisin de gauche
            if (j > 0 && !visite[i][j - 1]) {
                voisinsNonVisites.add(super.getCell(i, j - 1));
            }
            // voisin de droite
            if (j < largeur - 1 && !visite[i][j + 1]) {
                voisinsNonVisites.add(super.getCell(i, j + 1));
            }
            if (voisinsNonVisites.size() > 0) {
                Cells choix = voisinsNonVisites.get((int) (Math.random() * voisinsNonVisites.size()));
                int k = choix.x;
                int l = choix.y;
                // suppression du mur entre (i,j) et (k,l)
                if (i == k) {
                    // mur vertical
                    super.getCell(k, l).setWall(false);
                } else {
                    // mur horizontal
                    super.getCell(k, l).setWall(false);
                }
                visite[k][l] = true;
                pile.add(choix);
            } else {
                pile.pop();
            }
        }
        // Placement du joueur au hasard
        Random rand = new Random();
        int joueurLigne, joueurColonne;
        do {
            joueurLigne = rand.nextInt(hauteur);
            ;
            joueurColonne = rand.nextInt(largeur);
            ;
        } while (super.getCell(joueurLigne, joueurColonne).getType() == CellType.MUR);
        super.getCell(joueurLigne, joueurColonne).setJoueur(true);
        // notifier les observateurs
        super.notifierObservateurs();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Cells[] cell : this.getCells()) {
            for (Cells c : cell) {
                // only for debugging
                switch (c.getType()) {
                    case MUR -> sb.append('#');
                    case VIDE -> sb.append(' ');
                    case JOUEUR -> sb.append('J');
                    case SORTIE -> sb.append('S');
                    case CHEMIN -> sb.append('.');
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        PerfectLabyrinthe lab = new PerfectLabyrinthe(20, 20);
        lab.generate();
        System.out.println(lab.toString());
    }
}
