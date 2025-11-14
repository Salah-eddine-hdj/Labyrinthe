package model.labyrinthe;

public class PerfectLabyrinthe extends Labyrinthe {

    public PerfectLabyrinthe(int lignes, int colonnes) {
        super(lignes, colonnes, 0.7);
    }

    @Override
    public void generate() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
