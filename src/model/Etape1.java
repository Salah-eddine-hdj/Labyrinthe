package model;

import java.util.HashMap;
import java.util.Map;

public class Etape1 {

    private final Map<String, NiveauConfiguration> configurations;

    public Etape1() {
        this.configurations = new HashMap<>();
        configurerNiveauFacile(); 
        configurerNiveauMoyen();
        configurerNiveauDifficile();
    }

    private void configurerNiveauFacile() {
        configurations.put("FACILE", new NiveauConfiguration("FACILE",10,10,0.20));
    }

    private void configurerNiveauMoyen() {
        configurations.put("MOYEN", new NiveauConfiguration("MOYEN",10,10,0.30));
    }

    private void configurerNiveauDifficile() {
        configurations.put("DIFFICILE", new NiveauConfiguration("DIFFICILE",10,10,0.50));
    }


    public NiveauConfiguration getConfig(String difficulte) {
        return configurations.get(difficulte.toUpperCase());
    }
}
