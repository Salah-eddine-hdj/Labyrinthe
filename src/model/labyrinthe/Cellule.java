package model.labyrinthe;

@Deprecated // Use Cells class instead
public class Cellule {
    public final int ligne;
    public final int colonne;

    public Cellule(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }
}