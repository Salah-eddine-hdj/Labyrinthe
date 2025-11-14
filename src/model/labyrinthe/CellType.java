package model.labyrinthe;

public enum CellType {
    JOUEUR('J'),
    SORTIE('S'),
    CHEMIN('C'),
    MUR('M'),
    VIDE('.');

    private final char symbol;

    CellType(char symbol) {
        this.symbol = symbol;
    }

    @Deprecated
    public char getSymbol() {
        return symbol;
    }
}
