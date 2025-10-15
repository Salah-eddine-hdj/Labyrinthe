package utils;

import model.Labyrinthe;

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

}
