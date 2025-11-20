package model.labyrinthe;

import java.util.*;

import model.Cells;
import utils.Stats;
import view.LabyrintheObservateur;

public class Labyrinthe {

    protected int largeur;
    protected int hauteur;
    private double pourcentMur;
    private int distanceMinimale;
    private int joueurX;
    private int joueurY;

    private Cells[][] labyrinthe;
    // public char[][] labyrintheVisible = new char[hauteur][largeur]; // Gere la
    // vue percue par le joueur
    private List<LabyrintheObservateur> observateurs = new ArrayList<>();

    private Random rand = new Random();

    public Labyrinthe(int l, int h) {
        this.largeur = l;
        this.hauteur = h;
        this.distanceMinimale = (l + h) / 2 - 1;
        this.labyrinthe = new Cells[hauteur][largeur];
        init();
    }

    public Labyrinthe(int l, int h, double pMur) {
        this.largeur = l;
        this.hauteur = h;
        this.distanceMinimale = (l + h) / 2 - 1; // A tester
        this.pourcentMur = pMur;
        this.labyrinthe = new Cells[hauteur][largeur];
        init();
    }

    public Labyrinthe(int l, int h, double pMur, int[] entry, int[] exit) {
        this(l, h, pMur);
        this.setJoueurPosition(l, h);
        this.joueurX = entry[0];
        this.joueurY = entry[1];
        this.getCell(exit[0], exit[1]).setExit(true);
    }

    public Labyrinthe(int l, int h, double pMur, int[] entry, int[] exit, int[][] walls) {
        this(l, h, pMur, entry, exit);
        for (int[] wall : walls) {
            this.getCell(wall[0], wall[1]).setWall(true);
        }
    }
    /*
     * public Labyrinthe(int largeur, int hauteur, boolean parfait) {
     * this.largeur = largeur;
     * this.hauteur = hauteur;
     * this.labyrinthe = new Cells[hauteur][largeur];
     * 
     * murVerticaux = new boolean[hauteur][largeur - 1];
     * murHorizontaux = new boolean[hauteur - 1][largeur];
     * 
     * for (int i = 0; i < hauteur; i++) Arrays.fill(murVerticaux[i], true);
     * for (int i = 0; i < hauteur - 1; i++) Arrays.fill(murHorizontaux[i], true);
     * 
     * if (parfait) {
     * genererLabyrintheParfait();
     * } else {
     * generate();
     * }
     * 
     * convertirVersCells();
     * 
     * labyrinthe[0][0].setJoueur(true);
     * labyrinthe[hauteur - 1][largeur - 1].setExit(true);
     * 
     * notifierObservateurs();
     * }
     */

    @Deprecated
    // Dépréciée : utilisez le constructeur Labyrinthe(int l, int h, double pMur,
    // int[] entry, int[] exit, int[][] walls) à la place
    public Labyrinthe(char[][] tableau) {
        this.hauteur = tableau.length;
        this.largeur = tableau[0].length;
        this.distanceMinimale = (tableau[0].length + tableau.length) / 2 - 1;
        labyrinthe = new Cells[hauteur][largeur];

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                Cells cell = new Cells(x, y);
                char c = tableau[y][x];

                switch (c) {
                    case '#':
                        cell.setWall(true);
                        break;
                    case 'S':
                        cell.setExit(true);
                        break;
                    case 'J':
                        cell.setJoueur(true);
                        joueurX = x;
                        joueurY = y;
                        break;
                    case '.':
                        cell.setPath(true);
                        break;
                    default:
                        break;
                }
                labyrinthe[y][x] = cell;
            }
        }
        notifierObservateurs();
    }

    public Cells[][] getCells() {
        return labyrinthe;
    }

    public int getLargeur() {
        return largeur;
    }

    public double getPourcentMur() {
        return pourcentMur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public int getCellCount() {
        return largeur * hauteur;
    }

    public void ajouterObservateur(LabyrintheObservateur obs) {
        observateurs.add(obs);
    }

    public void supprimerObservateur(LabyrintheObservateur obs) {
        observateurs.remove(obs);
    }

    public void notifierObservateurs() {
        for (LabyrintheObservateur obs : observateurs) {
            obs.update(this);
        }
    }

    // Initialise le labyrinthe vide
    private void init() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                labyrinthe[i][j] = new Cells(i, j);
            }
        }
        notifierObservateurs();
    }

    // Génére le labyrinthe
    public void generate() {
        if (!hasPlayer()) {
            joueurX = rand.nextInt(hauteur);
            joueurY = rand.nextInt(largeur);
            labyrinthe[joueurX][joueurY] = new Cells(joueurX, joueurY);
            this.setJoueurPosition(joueurX, joueurY);
        }
        int[] sortie = new int[2];
        if (!hasExit()) {
            sortie = chooseExit(joueurX, joueurY);
            labyrinthe[sortie[0]][sortie[1]] = new Cells(joueurX, joueurY);
            System.out.println("Sortie choisie en : " + sortie[0] + " " + sortie[1]);
            labyrinthe[sortie[0]][sortie[1]].setExit(true);
        } else {
            // get sortie position
            for (int i = 0; i < hauteur; i++) {
                for (int j = 0; j < largeur; j++) {
                    if (labyrinthe[i][j].isExit()) {
                        sortie[0] = i;
                        sortie[1] = j;
                    }
                }
            }
        }
        System.out.println(
                "Is exit ? in  " + sortie[0] + " " + sortie[1] + " : " + labyrinthe[sortie[0]][sortie[1]].isExit());

        // Genere un chemin entre le joueur et la sortie
        if (distanceMinimale <= 4)
            generatePath(joueurX, joueurY, sortie[0], sortie[1]);
        else {
            int P1x = rand.nextInt(hauteur);
            int P1y = rand.nextInt(largeur);
            generatePath(joueurX, joueurY, P1x, P1y);

            if (distanceMinimale <= 6) {
                generatePath(P1x, P1y, sortie[0], sortie[1]);
            } else {
                int P2x = rand.nextInt(hauteur);
                int P2y = rand.nextInt(largeur);
                generatePath(P1x, P1y, P2x, P2y);
                generatePath(P2x, P2y, sortie[0], sortie[1]);
            }
        }
        this.ajoutMurs(Stats.pourcentToNumber(this, pourcentMur));

        for (int i = 0; i < this.hauteur; i++) {
            for (int j = 0; j < this.largeur; j++) {
                /*
                 * If si on veut mettre des bordures dans le lab
                 * if((i == 0 || j == 0 || i==this.hauteur -1 || j==this.largeur -1)&&
                 * !this.getCell(i,j).isExit()){
                 * this.getCell(i,j).setWall(true);
                 * }
                 */
                if (this.getCell(i, j).getType() == CellType.VIDE) {
                    this.getCell(i, j).setPath(true);
                }
            }
        }

        notifierObservateurs();
    }

    // Choisit une case pour la sortie à distance minimale du joueur
    private int[] chooseExit(int jx, int jy) {

        List<int[]> sortiesPossibles = new ArrayList<>(); // Liste des sorties possibles

        for (int x = 0; x < hauteur; x++) {
            for (int y = 0; y < largeur; y++) {

                int diffX = x - jx;
                if (diffX < 0)
                    diffX = -diffX;

                int diffY = y - jy;
                if (diffY < 0)
                    diffY = -diffY;

                int dist = diffX + diffY;

                if (dist >= distanceMinimale && labyrinthe[x][y].canAccess()) {
                    sortiesPossibles.add(new int[] { x, y });
                }
            }
        }
        // Choisit aléatoirement une sortie parmi celles possibles
        return sortiesPossibles.get(rand.nextInt(sortiesPossibles.size()));
    }

    // Génére un chemin entre joueur et sortie (avec algo de Dijkstra vu en graphe)
    private void generatePath(int P1x, int P1y, int P2x, int P2y) {

        int x = P1x;
        int y = P1y;

        while (x != P2x || y != P2y) {

            int dx = 0, dy = 0;

            if (x < P2x)
                dx = 1; // Axe des X
            else if (x > P2x)
                dx = -1;
            else
                dx = 0;

            if (y < P2y)
                dy = 1; // Axe des Y
            else if (y > P2y)
                dy = -1;
            else
                dy = 0;

            // Une chance sur 2 de bouger X ou Y en premier
            if (rand.nextInt(2) == 0) {
                if (x != P2x)
                    x += dx;
                else if (y != P2y)
                    y += dy;
            } else {
                if (y != P2y)
                    y += dy;
                else if (x != P2x)
                    x += dx;
            }

            if (labyrinthe[x][y].canAccess() && labyrinthe[x][y].getType() == CellType.VIDE) { // On marque la case que
                                                                                               // si elle est vide
                labyrinthe[x][y] = new Cells(x, y);
                labyrinthe[x][y].setPath(true);
            }
        }
        notifierObservateurs();
    }

    // Affiche le labyrinthe
    public void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                char ch = labyrinthe[i][j].isWall() ? '#' : ' ';
                if (labyrinthe[i][j].isJoueur())
                    ch = 'J';
                else if (labyrinthe[i][j].isExit())
                    ch = 'S';
                else if (labyrinthe[i][j].isPath())
                    ch = '.';
                // System.out.print(ch + " ");
                str.append(ch).append(" ");
            }
            // System.out.println();
            str.append("\n");
        }
        return str.toString();
    }

    // Ajout de murs sur le labyrinthe
    public void ajoutMurs(int nbrMurs) {

        List<Cells> positionsLibres = new ArrayList<>();

        for (int i = 0; i < this.hauteur; i++) {
            for (int j = 0; j < this.largeur; j++) {
                if (this.getCell(i, j).getType() == CellType.VIDE) {
                    positionsLibres.add(this.getCell(i, j));
                }
            }
        }

        Collections.shuffle(positionsLibres);

        for (int i = 0; i < nbrMurs && i < positionsLibres.size(); i++) {
            positionsLibres.get(i).setWall(true);
        }
    }

    // --- MAIN pour tester ---
    public static void main(String[] args) {
        Labyrinthe lab = new Labyrinthe(10, 10, 0.3);
        lab.generate();
        lab.display();
    }

    public Cells getCell(int x, int y) {
        return labyrinthe[x][y];
    }

    public boolean hasPlayer() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                if (labyrinthe[i][j].isJoueur()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasExit() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                if (labyrinthe[i][j].isExit()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getJoueurX() {
        return joueurX;
    }

    public int getJoueurY() {
        return joueurY;
    }

    public int[] getJoueurPosition() {
        return new int[] { joueurX, joueurY };
    }

    public void setJoueurPosition(int x, int y) {
        this.joueurX = x;
        this.joueurY = y;
        // then get cell to set joueur
        this.getCell(x, y).setJoueur(true);
    }
    /*
     * private List<Cells> voisins(int ligne, int colonne) {
     * List<Cells> v = new ArrayList<>();
     * if (ligne > 0) {
     * v.add(new Cells(ligne - 1, colonne));
     * }
     * if (ligne < this.hauteur - 1) {
     * v.add(new Cells(ligne + 1, colonne));
     * }
     * if (colonne > 0) {
     * v.add(new Cells(ligne, colonne - 1));
     * }
     * if (colonne < this.largeur - 1) {
     * v.add(new Cells(ligne, colonne + 1));
     * }
     * return v;
     * }
     * 
     * private void enleverMur(int l1, int c1, int l2, int c2) {
     * if (l1 == l2) {
     * 
     * murVerticaux[Math.min(c1,c2)][l1] = false;
     * 
     * }
     * else if (c1 == c2) {
     * 
     * murHorizontaux[Math.min(l1,l2)][c1] = false;
     * 
     * 
     * }
     */

}
