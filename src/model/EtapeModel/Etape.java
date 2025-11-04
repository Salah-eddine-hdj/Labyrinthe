package model.EtapeModel;

import java.util.ArrayList;

public class Etape {
    private boolean finish = false;
    private final ArrayList<NiveauConfiguration> configurations;

    Etape(ArrayList<NiveauConfiguration> configurations) {
        this.configurations = new ArrayList<>();
        this.configurations.addAll(configurations);
    }

    @Deprecated
    private void configurerNiveauFacile() {
        configurations.add(new NiveauConfiguration("FACILE", 10, 10, 0.20));
    }

    @Deprecated
    private void configurerNiveauMoyen() {
        configurations.add(new NiveauConfiguration("MOYEN", 10, 10, 0.30));
    }

    @Deprecated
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

    public boolean isFinish() {
        return finish;
    }

    public void setFinish(boolean finish2) {
        this.finish = finish2;
    }
}
