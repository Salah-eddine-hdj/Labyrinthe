package controller;

import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Player;
import model.ProfileManager;
import view.ModeHistoire; 

public class ProfileController {

    private ProfileManager profileManager;
    private Stage primaryStage;
    private Scene menuScene;
    private Player player; 

    public ProfileController(Stage primaryStage, Scene menuScene) {
        this.profileManager = new ProfileManager(); 
        this.primaryStage = primaryStage;
        this.menuScene = menuScene;
    }

    public void handleCreateProfile(String nom) {
        if (nom == null || nom.trim().isEmpty() || profileManager.playerExists(nom)) {
            return; 
        }
        this.player = new Player(nom);
        profileManager.savePlayerProgress(this.player); 
        showProgressionScene(); 
    }

    public void handleLoadProfile(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return; 
        }
        Player loadedPlayer = profileManager.getPlayer(nom);
        if (loadedPlayer != null) {
            /*le joueur exist on le stocke et on continue*/
            this.player = loadedPlayer; 
            showProgressionScene();
        }
    }

    private void showProgressionScene() {
        Scene progressionScene = ModeHistoire.createProgressionScene(primaryStage, menuScene, this.player);
        primaryStage.setScene(progressionScene);
    }
}