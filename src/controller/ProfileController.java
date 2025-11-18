/*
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
    private Player currentPlayer; 

    public ProfileController(Stage primaryStage, Scene menuScene) {
        this.profileManager = new ProfileManager();
        this.primaryStage = primaryStage;
        this.menuScene = menuScene;
    }
        
    public boolean isEmpty(String name){
        if(name.equals("")){
            return true;    
        }
        return false;
    }


    public void handleCreateProfile(String nom) {
        if (nom == null || nom.trim().isEmpty() || profileManager.playerExists(nom)) {
            return; 
        }
        // Utilise le constructeur à 1 argument
        this.currentPlayer = new Player(nom); 
        profileManager.savePlayerProgress(this.currentPlayer);
        showProgressionScene(); 
    }

    public void handleLoadProfile(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return;
        }
        Player loadedPlayer = profileManager.getPlayer(nom);
        if (loadedPlayer != null) {
            this.currentPlayer = loadedPlayer; 
            showProgressionScene();
        }
    }

    private void showProgressionScene() {
        Scene progressionScene = ModeHistoire.createProgressionScene(
            primaryStage, 
            menuScene, 
            this.currentPlayer,
            this.profileManager 
        );
        primaryStage.setScene(progressionScene);
    }


    public void handleDeleteProfile(String nom){
        if (nom == null || nom.trim().isEmpty()) {
            return;
        }
        if (profileManager.playerExists(nom)) {
            profileManager.deletePlayer(nom);
            System.out.println("Profil supprimé : " + nom);
        }else{
            System.out.println("Rien avec ce nom : " + nom);
        }
    }
}
*/