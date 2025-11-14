package model.labyrinthe;

public enum CellType {
    JOUEUR('J'),
    SORTIE('S'),
    CHEMIN('C'),
    MUR('M'),
    VIDE('.');

    private final char symbol;

    @Deprecated
    CellType(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }
}
