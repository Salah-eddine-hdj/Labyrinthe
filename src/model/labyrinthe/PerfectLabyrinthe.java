package model.labyrinthe;

import java.util.*;

public class PerfectLabyrinthe extends Labyrinthe {

    private boolean[][] murVerticaux;
    private boolean[][] murHorizontaux;
    private Random rand = new Random();
    int distanceMin;

    public PerfectLabyrinthe(int largeur, int hauteur,int distanceMin) {
        super(largeur, hauteur);
        this.distanceMin = distanceMin;
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        do {
            initialiserMurs();
            this.generate();
        } while (!checkMinDistance());

    }

    public PerfectLabyrinthe(int largeur, int hauteur) {
        super(largeur, hauteur);
        
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

      
        initialiserMurs();
        this.generate();
    }
       


    private void initialiserMurs() {
        for (int i = 0; i < hauteur; i++){
            Arrays.fill(murVerticaux[i], true);
        }

        for (int i = 0; i < hauteur - 1; i++){
            Arrays.fill(murHorizontaux[i], true);
        }
    }

    private boolean checkMinDistance() {
    int distance = (this.largeur - 1) + (this.hauteur - 1);

    return distance >= this.distanceMin;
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
        int murColIndex = Math.min(c1, c2);
        
        if (murColIndex >= 0 && murColIndex < largeur - 1) {
            murVerticaux[l1][murColIndex] = false;
        }
    }
    else if (c1 == c2) {
        int murLigneIndex = Math.min(l1, l2);
        
        if (murLigneIndex >= 0 && murLigneIndex < hauteur - 1) {
            murHorizontaux[murLigneIndex][c1] = false;
        }
    }
}

    public void generate() {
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

    public void testConsole() {
        System.out.println("=== LABYRINTHE PARFAIT " + largeur + "x" + hauteur + " ===");

        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");

        for (int row = 0; row < hauteur; row++) {

            System.out.print("|");

            for (int col = 0; col < largeur; col++) {

                System.out.print("   ");

                boolean murDroit;
                if (col == largeur - 1) {
                    murDroit = true;
                } else {
                    murDroit = murVerticaux[row][col];
                }

                System.out.print(murDroit ? "|" : " ");
            }
            System.out.println();

            if (row < hauteur - 1) {
                for (int col = 0; col < largeur; col++) {

                    boolean murBas = murHorizontaux[row][col];

                    System.out.print("+");
                    System.out.print(murBas ? "---" : "   ");
                }
                System.out.println("+");
            }
        }

        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }

    public boolean[][] getMurHorizontaux(){
        return murHorizontaux;
    }

    public boolean[][] getMurVerticaux(){
        return murVerticaux;
    }

    public static void main(String[] args) {
        PerfectLabyrinthe lab = new PerfectLabyrinthe(10, 10);
        lab.testConsole();
    }
}
