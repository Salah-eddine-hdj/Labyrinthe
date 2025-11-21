package model.labyrinthe;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Stack;

/**
 * Génère un labyrinthe "parfait" (un seul chemin entre deux cases quelconques)
 * représenté par deux tableaux de murs : murVerticaux[hauteur][largeur-1] et
 * murHorizontaux[hauteur-1][largeur]
 */
public class PerfectLabyrinthe extends Labyrinthe {

    private boolean[][] murVerticaux;
    private boolean[][] murHorizontaux;
    private Random rand = new Random();
    int distanceMin;

    public PerfectLabyrinthe(int largeur, int hauteur, int distanceMin) {
        super(largeur, hauteur);
        this.distanceMin = distanceMin;
        // defensive: largeur must be >= 1, but arrays need largeur-1 / hauteur-1 dimensions
        if (largeur < 1 || hauteur < 1) {
            throw new IllegalArgumentException("largeur et hauteur doivent être >= 1");
        }
        if (largeur >= 2) {
            murVerticaux = new boolean[hauteur][largeur - 1];
        } else {
            murVerticaux = new boolean[hauteur][0];
        }
        if (hauteur >= 2) {
            murHorizontaux = new boolean[hauteur - 1][largeur];
        } else {
            murHorizontaux = new boolean[0][largeur];
        }

        do {
            initialiserMurs();
            this.generate();
        } while (!checkMinDistance());
    }

    public PerfectLabyrinthe(int largeur, int hauteur) {
        super(largeur, hauteur);
        // set a reasonable default minimal distance (Manhattan between opposite corners)
        this.distanceMin = (largeur - 1) + (hauteur - 1);

        if (largeur < 1 || hauteur < 1) {
            throw new IllegalArgumentException("largeur et hauteur doivent être >= 1");
        }
        if (largeur >= 2) {
            murVerticaux = new boolean[hauteur][largeur - 1];
        } else {
            murVerticaux = new boolean[hauteur][0];
        }
        if (hauteur >= 2) {
            murHorizontaux = new boolean[hauteur - 1][largeur];
        } else {
            murHorizontaux = new boolean[0][largeur];
        }

        initialiserMurs();
        this.generate();
    }

    private void initialiserMurs() {
        // Remplit tous les murs à true (présents)
        for (int i = 0; i < murVerticaux.length; i++) {
            Arrays.fill(murVerticaux[i], true);
        }
        for (int i = 0; i < murHorizontaux.length; i++) {
            Arrays.fill(murHorizontaux[i], true);
        }
    }

    /**
     * Vérifie que la distance maximale possible (coin à coin) est >= distanceMin
     */
    private boolean checkMinDistance() {
        int maxDistance = (this.largeur - 1) + (this.hauteur - 1);
        return maxDistance >= this.distanceMin;
    }

    private List<int[]> voisinsNonVisites(int ligne, int colonne, boolean[][] visite) {
        List<int[]> v = new ArrayList<>();

        if (ligne > 0 && !visite[ligne - 1][colonne])
            v.add(new int[] { ligne - 1, colonne });
        if (ligne < hauteur - 1 && !visite[ligne + 1][colonne])
            v.add(new int[] { ligne + 1, colonne });
        if (colonne > 0 && !visite[ligne][colonne - 1])
            v.add(new int[] { ligne, colonne - 1 });
        if (colonne < largeur - 1 && !visite[ligne][colonne + 1])
            v.add(new int[] { ligne, colonne + 1 });

        return v;
    }

    private void enleverMur(int l1, int c1, int l2, int c2) {
        if (l1 == l2) {
            // même ligne -> mur vertical entre c1 et c2
            int colIndex = Math.min(c1, c2);
            if (colIndex >= 0 && colIndex < (largeur - 1)) {
                murVerticaux[l1][colIndex] = false;
            }
        } else if (c1 == c2) {
            // même colonne -> mur horizontal entre l1 et l2
            int rowIndex = Math.min(l1, l2);
            if (rowIndex >= 0 && rowIndex < (hauteur - 1)) {
                murHorizontaux[rowIndex][c1] = false;
            }
        }
    }

    @Override
    public void generate() {
        // Algorithme DFS itératif pour creuser le labyrinthe parfait
        boolean[][] visite = new boolean[hauteur][largeur];
        Stack<int[]> pile = new Stack<>();

        int ligne = 0;
        int colonne = 0;

        pile.push(new int[] { ligne, colonne });
        visite[ligne][colonne] = true;

        while (!pile.isEmpty()) {
            int[] c = pile.peek();
            int l = c[0];
            int co = c[1];

            List<int[]> voisins = voisinsNonVisites(l, co, visite);

            if (!voisins.isEmpty()) {
                int[] next = voisins.get(rand.nextInt(voisins.size()));
                enleverMur(l, co, next[0], next[1]);

                visite[next[0]][next[1]] = true;
                pile.push(next);
            } else {
                pile.pop();
            }
        }
    }

    /**
     * Affiche une représentation ASCII du labyrinthe fondée sur les tableaux de murs.
     * Utile pour debug en console.
     */
    public void testConsole() {
        System.out.println("=== LABYRINTHE PARFAIT " + largeur + "x" + hauteur + " ===");

        // ligne supérieure
        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");

        for (int row = 0; row < hauteur; row++) {

            // contenu et murs verticaux à droite de chaque cellule
            System.out.print("|");
            for (int col = 0; col < largeur; col++) {
                System.out.print("   ");
                boolean murDroit = (col == largeur - 1) ? true : murVerticaux[row][col];
                System.out.print(murDroit ? "|" : " ");
            }
            System.out.println();

            // murs horizontaux sous la ligne (sauf après la dernière ligne)
            if (row < hauteur - 1) {
                for (int col = 0; col < largeur; col++) {
                    boolean murBas = murHorizontaux[row][col];
                    System.out.print("+");
                    System.out.print(murBas ? "---" : "   ");
                }
                System.out.println("+");
            }
        }

        // ligne inférieure
        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }

    public static void main(String[] args) {
        PerfectLabyrinthe lab = new PerfectLabyrinthe(10, 10);
        lab.testConsole();
    }
}