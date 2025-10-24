package controller;

import java.util.*;
import view.ModeHistoire;
import view.ModeLibre;
import view.Options;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class MenuController {

    Stage stg;

    public MenuController(Stage stg) {
        this.stg = stg;
    }

    /*
     * On reprend les fonctions qui qui etait deja presentes
     * dans Menu mais on gere ca avec le controlleur pour faire plus propre
     */
    public void gererModeLibre() {
        stg.setScene(ModeLibre.getScene(stg, stg.getScene()));
    }

    public void gererModeHistoire() {
        stg.setScene(ModeHistoire.getScene(stg, stg.getScene()));
    }

    public void gererQuitter() {
        stg.close();
    }

    public void gererOptions() {
        stg.setScene(Options.getScene(stg, stg.getScene()));
    }


}
