package model.EtapeModel;

import java.util.ArrayList;

public class Etape {
    private boolean finish = false;
    private final ArrayList<NiveauConfiguration> configurations;
            // By default, an Etape is not a perfect labyrinth
    private boolean isPerfectLabyrinth = false;

    Etape(ArrayList<NiveauConfiguration> configurations) {
        this.configurations = new ArrayList<>();
        this.configurations.addAll(configurations);
    }
    Etape(ArrayList<NiveauConfiguration> configurations , boolean isPerfectLabyrinth) {
        this.configurations = new ArrayList<>();
        this.configurations.addAll(configurations);
        this.isPerfectLabyrinth = isPerfectLabyrinth;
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
    public boolean isPerfectLabyrinth() {
        return isPerfectLabyrinth;
    }
}
