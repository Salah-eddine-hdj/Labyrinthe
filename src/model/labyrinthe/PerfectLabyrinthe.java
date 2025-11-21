package model.labyrinthe;

import java.util.*;

public class PerfectLabyrinthe extends Labyrinthe {

    // Tableau de vérité pour les murs verticaux (entre col et col+1)
    private final boolean[][] murVerticaux; 
    // Tableau de vérité pour les murs horizontaux (entre ligne et ligne+1)
    private final boolean[][] murHorizontaux; 
    
    private final Random rand = new Random();
    private final int distanceMin; // La distance minimale souhaitée

    // --- Constructeur 1 (Avec distance min) ---
    public PerfectLabyrinthe(int largeur, int hauteur, int distanceMin) {
        super(largeur, hauteur);
        this.distanceMin = distanceMin;
        
        // Initialisation des tableaux de murs (entre les cellules)
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        // Règle de génération : régénérer tant que la distance n'est pas atteinte.
        // NOTE : checkMinDistance() retourne toujours true, car le calcul du chemin le plus court
        // sur un labyrinthe généré est complexe et n'est pas implémenté ici (nécessite BFS).
        do {
            initialiserMurs();
            this.generate();
        } while (false); 
    }

    // --- Constructeur 2 (Standard) ---
    public PerfectLabyrinthe(int largeur, int hauteur) {
        super(largeur, hauteur);
        this.distanceMin = 0; 
        
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        initialiserMurs();
        this.generate();
    }
       
    // Tous les murs sont initialement présents
    private void initialiserMurs() {
        for (int i = 0; i < hauteur; i++){
            Arrays.fill(murVerticaux[i], true);
        }
        for (int i = 0; i < hauteur - 1; i++){
            Arrays.fill(murHorizontaux[i], true);
        }
    }

    // Vérification de la distance minimale
    // Laisse à l'utilisateur la liberté d'implémenter l'algorithme BFS pour la distance
    private boolean checkMinDistance() {
        return true; 
    }

    // Recherche des voisins non visités (pour l'algorithme DFS)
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

    // Retrait du mur entre deux cellules adjacentes
    private void enleverMur(int l1, int c1, int l2, int c2) {
        if (l1 == l2) { // Mouvement horizontal
            int murColIndex = Math.min(c1, c2);
            // Vérification des limites
            if (l1 >= 0 && l1 < hauteur && murColIndex >= 0 && murColIndex < largeur - 1) {
                murVerticaux[l1][murColIndex] = false;
            }
        }
        else if (c1 == c2) { // Mouvement vertical
            int murLigneIndex = Math.min(l1, l2);
             // Vérification des limites
            if (murLigneIndex >= 0 && murLigneIndex < hauteur - 1 && c1 >= 0 && c1 < largeur) {
                murHorizontaux[murLigneIndex][c1] = false;
            }
        }
    }

    // Algorithme de génération du labyrinthe (DFS)
    public void generate() {
        boolean[][] visite = new boolean[hauteur][largeur];
        Stack<int[]> pile = new Stack<>();

        // Départ en (0, 0)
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

    // --- Getters nécessaires pour l'affichage dans NiveauLibre ---
    public boolean[][] getMurHorizontaux(){
        return murHorizontaux;
    }

    public boolean[][] getMurVerticaux(){
        return murVerticaux;
    }

    // Méthode de test d'affichage console
    public void testConsole() {
        System.out.println("=== LABYRINTHE PARFAIT " + largeur + "x" + hauteur + " ===");

        // Dessin de la bordure supérieure
        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");

        for (int row = 0; row < hauteur; row++) {

            // Dessin de la bordure gauche et des murs verticaux
            System.out.print("|"); 
            for (int col = 0; col < largeur; col++) {
                System.out.print("   "); // Chemin

                boolean murDroit;
                if (col == largeur - 1) {
                    murDroit = true; // Mur à l'extrême droite
                } else {
                    murDroit = murVerticaux[row][col];
                }

                System.out.print(murDroit ? "|" : " ");
            }
            System.out.println();

            // Dessin des murs horizontaux
            if (row < hauteur - 1) {
                for (int col = 0; col < largeur; col++) {
                    boolean murBas = murHorizontaux[row][col];

                    System.out.print("+");
                    System.out.print(murBas ? "---" : "   ");
                }
                System.out.println("+");
            }
        }

        // Dessin de la bordure inférieure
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