package model.labyrinthe;

import java.util.*;
import model.Cells;

public class PerfectLabyrinthe extends Labyrinthe {

    private final boolean[][] murVerticaux; 
    private final boolean[][] murHorizontaux; 
    private final Random rand = new Random();
    private final int distanceMin;

    public PerfectLabyrinthe(int largeur, int hauteur, int distanceMin) {
        super(largeur, hauteur);
        this.distanceMin = distanceMin;
        
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        do {
            initialiserMurs();
            this.genererLabyrinthe();
        } while (false); 
        
        placerJoueurEtSortie();
    }

    public PerfectLabyrinthe(int largeur, int hauteur) {
        super(largeur, hauteur);
        this.distanceMin = 0; 
        
        murVerticaux = new boolean[hauteur][largeur - 1];
        murHorizontaux = new boolean[hauteur - 1][largeur];

        initialiserMurs();
        this.genererLabyrinthe();
        
        placerJoueurEtSortie();
    }
    
    private void placerJoueurEtSortie() {
        int joueurX = rand.nextInt(hauteur);
        int joueurY = rand.nextInt(largeur);
        this.setJoueurPosition(joueurX, joueurY);
        int sortieX, sortieY;
        int distanceMinimale = (hauteur + largeur) / 3; 
        
        do {
            sortieX = rand.nextInt(hauteur);
            sortieY = rand.nextInt(largeur);
            int distance = Math.abs(sortieX - joueurX) + Math.abs(sortieY - joueurY);
            if (distance >= distanceMinimale) {
                break;
            }
        } while (true);
        
        this.getCell(sortieX, sortieY).setExit(true);
    }
       
    private void initialiserMurs() {
        // Remplit tous les murs à true (présents)
        for (int i = 0; i < murVerticaux.length; i++) {
            Arrays.fill(murVerticaux[i], true);
        }
        for (int i = 0; i < hauteur - 1; i++){
            Arrays.fill(murHorizontaux[i], true);
        }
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
            if (l1 >= 0 && l1 < hauteur && murColIndex >= 0 && murColIndex < largeur - 1) {
                murVerticaux[l1][murColIndex] = false;
            }
        }
        else if (c1 == c2) {
            int murLigneIndex = Math.min(l1, l2);
            if (murLigneIndex >= 0 && murLigneIndex < hauteur - 1 && c1 >= 0 && c1 < largeur) {
                murHorizontaux[murLigneIndex][c1] = false;
            }
        }
    }

    private void genererLabyrinthe() {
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

    public boolean deplacerJoueur(int deltaX, int deltaY) {
        int joueurX = this.getJoueurX();
        int joueurY = this.getJoueurY();
        
        int nouveauX = joueurX + deltaX;
        int nouveauY = joueurY + deltaY;
        
        if (nouveauX < 0 || nouveauX >= hauteur || nouveauY < 0 || nouveauY >= largeur) {
            System.out.println("Déplacement hors limites");
            return false;
        }
        
        boolean murBloque = false;
        
        if (deltaX == 1 && deltaY == 0) { 
            murBloque = murHorizontaux[joueurX][joueurY];
        } 
        else if (deltaX == -1 && deltaY == 0) { 
            murBloque = (nouveauX >= 0) && murHorizontaux[nouveauX][nouveauY];
        } 
        else if (deltaX == 0 && deltaY == 1) { 
            murBloque = murVerticaux[joueurX][joueurY];
        } 
        else if (deltaX == 0 && deltaY == -1) { 
            murBloque = (nouveauY >= 0) && murVerticaux[nouveauX][nouveauY];
        }
        
        if (murBloque) {
            System.out.println("Mur bloquant le passage !");
            return false;
        }
        
        if (getCell(nouveauX, nouveauY).isExit()) {
            genererLabyrinthe();
            placerJoueurEtSortie();
        }
        
        getCell(joueurX, joueurY).setJoueur(false);
        this.setJoueurPosition(nouveauX, nouveauY);
        
        notifierObservateurs();
        
        return true;
    }

    public boolean[][] getMurHorizontaux(){
        return murHorizontaux;
    }


    public int getDistanceMinimale() {
        return distanceMin;
    }

    public boolean[][] getMurVerticaux(){
        return murVerticaux;
    }

    public void testConsole() {
        System.out.println("=== LABYRINTHE PARFAIT " + largeur + "x" + hauteur + " ===");

        // ligne supérieure
        for (int col = 0; col < largeur; col++) {
            System.out.print("+---");
        }
        System.out.println("+");

        for (int row = 0; row < hauteur; row++) {

            System.out.print("|"); 
            for (int col = 0; col < largeur; col++) {
                Cells cell = getCell(row, col);
                String contenu;
                if (cell.isJoueur()) {
                    contenu = " J ";
                } else if (cell.isExit()) {
                    contenu = " S ";
                } else {
                    contenu = "   ";
                }
                System.out.print(contenu);

                boolean murDroit;
                if (col == largeur - 1) {
                    murDroit = true;
                } else {
                    murDroit = murVerticaux[row][col];
                }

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
        PerfectLabyrinthe lab = new PerfectLabyrinthe(20, 20);
        lab.testConsole();
    }
}