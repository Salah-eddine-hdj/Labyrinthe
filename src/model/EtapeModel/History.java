package model.EtapeModel;

import java.util.ArrayList;

public class History {
    private int level = 0;
    private int currentEtapeIndex = 0;
    private final ArrayList<Etape> Etapes = new ArrayList<>();

    public History() {
        Etapes.add(EtapeInit.createEtapeOne());
        Etapes.add(EtapeInit.createEtapeTwo());
        Etapes.add(EtapeInit.createEtapeThree());
        // only for testing perfect labyrinth need to setup it in good context
        Etapes.add(EtapeInit.createPerfectEtape());
    }

    public void nextLevel() {
        this.setEtapeFinish(true);
        if (level >= 2) {
            this.level = 0;
            this.currentEtapeIndex++;
        } else {
            this.level++;
        }
    }

    public boolean isFinished() {
        return this.currentEtapeIndex >= Etapes.size();
    }

    public NiveauConfiguration getCurrentLevelConfig() {
        return Etapes.get(currentEtapeIndex).getConfig(level);
    }

    public int getCurrentLevel() {
        return level;
    }

    public int getCurrentEtapeIndex() {
        return currentEtapeIndex;
    }

    public void setCurrentEtapeIndex(int index) {
        if (index >= 0 && index < Etapes.size()) {
            this.currentEtapeIndex = index;
            this.level = 0;
        }
    }

    private void setEtapeFinish(boolean finish) {
        Etapes.get(currentEtapeIndex).setFinish(finish);
    }

    public Etape getEtape(int index) {
        if (index >= 0 && index < Etapes.size()) {
            return Etapes.get(index);
        }
        return null;
    }
}
