package utils;

import model.labyrinthe.Labyrinthe;

public class Stats {
    public static int availableWallToadds(Labyrinthe labyrinthe) {
        int count = labyrinthe.getCellCount();
        long available = java.util.Arrays.stream(labyrinthe.getCells())
                .flatMap(java.util.Arrays::stream)
                .filter(cell -> cell.isAvailableForWall())
                .count();
        count -= available;
        return count;
    }

    public static int pourcentToNumber(Labyrinthe labyrinthe, double pourcent) {
        return (int) (labyrinthe.getCellCount() * pourcent);
    }
}
