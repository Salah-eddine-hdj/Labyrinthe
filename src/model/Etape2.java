package model;

import java.util.HashMap;
import java.util.Map;

import model.EtapeModel.NiveauConfiguration;

// do not use this class anymore car y a EtapeModel/Etape et EtapeInit
@Deprecated
public class Etape2 {

    private final Map<String, NiveauConfiguration> configurations;
    private static final int TAILLE_BASE = 10;

    public Etape2() {
        this.configurations = new HashMap<>();
        configurerNiveauFacile();
        configurerNiveauMoyen();
        configurerNiveauDifficile();
    }

    private void configurerNiveauFacile() {
        configurations.put("FACILE", new NiveauConfiguration("FACILE", TAILLE_BASE,
                TAILLE_BASE, 0.20));
    }

    private void configurerNiveauMoyen() {
        configurations.put("MOYEN", new NiveauConfiguration("MOYEN", TAILLE_BASE + 5, TAILLE_BASE + 5, 0.30));
    }

    private void configurerNiveauDifficile() {
        configurations.put("DIFFICILE", new NiveauConfiguration("DIFFICILE", TAILLE_BASE + 15, TAILLE_BASE + 15, 0.50));
    }

    public NiveauConfiguration getConfig(String difficulte) {
        return configurations.get(difficulte.toUpperCase());
    }
}