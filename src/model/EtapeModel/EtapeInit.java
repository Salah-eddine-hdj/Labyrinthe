package model.EtapeModel;

import java.util.ArrayList;
import java.util.List;

public class EtapeInit {
    public static Etape createEtapeOne() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 10, 10, 0.20));
        configurations.add(new NiveauConfiguration("MOYEN", 10, 10, 0.30));
        configurations.add(new NiveauConfiguration("DIFFICILE", 10, 10, 0.50));
        return new Etape(configurations);
    }

    public static Etape createEtapeTwo() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 15, 15, 0.25));
        configurations.add(new NiveauConfiguration("MOYEN", 15, 15, 0.35));
        configurations.add(new NiveauConfiguration("DIFFICILE", 15, 15, 0.55));
        return new Etape(configurations);
    }

    public static Etape createEtapeThree() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 20, 20, 0.30));
        configurations.add(new NiveauConfiguration("MOYEN", 20, 20, 0.40));
        configurations.add(new NiveauConfiguration("DIFFICILE", 20, 20, 0.60));
        return new Etape(configurations);
    }

    public static Etape createEtapeFour() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 7, 10, 0.30));
        configurations.add(new NiveauConfiguration("MOYEN", 10, 20, 0.40));
        configurations.add(new NiveauConfiguration("DIFFICILE", 10, 20, 0.60));
        return new Etape(configurations);
    }
    
    public static Etape createEtapeFive() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 25, 25, 0.28));
        configurations.add(new NiveauConfiguration("MOYEN", 25, 25, 0.38));
        configurations.add(new NiveauConfiguration("DIFFICILE", 25, 25, 0.55));
        return new Etape(configurations);
    }

    public static Etape createEtapeSix() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 30, 30, 0.30));
        configurations.add(new NiveauConfiguration("MOYEN", 30, 30, 0.45));
        configurations.add(new NiveauConfiguration("DIFFICILE", 30, 30, 0.65));
        return new Etape(configurations);
    }
    // test perfect labyrinth
    public static Etape createPerfectEtape() {
        ArrayList<NiveauConfiguration> configurations = new ArrayList<>();
        configurations.add(new NiveauConfiguration("FACILE", 5, 5, 0.10));
        configurations.add(new NiveauConfiguration("MOYEN", 5, 5, 0.20));
        configurations.add(new NiveauConfiguration("DIFFICILE", 5, 5, 0.30));
        return new Etape(configurations, true);
    }
}
