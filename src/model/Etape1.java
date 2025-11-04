package model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import model.EtapeModel.NiveauConfiguration;

@Deprecated // pareille que Etape2
public class Etape1 {

    private final ArrayList<NiveauConfiguration> configurations;

    public Etape1() {
        this.configurations = new ArrayList<>();
        configurerNiveauFacile();
        configurerNiveauMoyen();
        configurerNiveauDifficile();
    }

    private void configurerNiveauFacile() {
        configurations.add(new NiveauConfiguration("FACILE", 10, 10, 0.20));
    }

    private void configurerNiveauMoyen() {
        configurations.add(new NiveauConfiguration("MOYEN", 10, 10, 0.30));
    }

    private void configurerNiveauDifficile() {
        configurations.add(new NiveauConfiguration("DIFFICILE", 10, 10, 0.50));
    }

    public NiveauConfiguration getConfigFromDifficulty(String difficulte) {
        return configurations.stream()
                .filter(config -> config.getDifficulte().equalsIgnoreCase(difficulte))
                .findFirst()
                .orElse(null);
    }

    public NiveauConfiguration getConfig(int difficulte) {
        return configurations.get(difficulte);
    }
}
