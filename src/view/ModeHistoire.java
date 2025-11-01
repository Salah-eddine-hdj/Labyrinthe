package view;

import controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Labyrinthe;
import view.Niveau1;
import controller.GestionnaireHistoire;
import model.Etape1;
import model.NiveauConfiguration;
import model.Player;

public class ModeHistoire {
    
    private static final Etape1 ETAPE_1 = new Etape1(); 

    
    

    private static void lancerNiveau(Stage primaryStage, Scene menuScene, String difficulte) {
        
       
        NiveauConfiguration config = ETAPE_1.getConfig(difficulte);
        

        if (config == null) {
            System.err.println("Erreur: Configuration de difficulté non trouvée pour: " + difficulte);
            return;
        }

        
        Labyrinthe labyrinthe = new Labyrinthe(
            config.getHauteur(), 
            config.getLargeur(), 
            config.getPourcentageMur()
        );
        
      
        GameController controller = new GameController(
            labyrinthe, 
            primaryStage, 
            menuScene,    
            true 
        );
        
        controller.demarerPartie();
        
        primaryStage.setScene(Niveau1.getScene(primaryStage, menuScene, labyrinthe, controller));
    }

    private static Scene createProgressionScene(Stage primaryStage, Scene menuScene) {
        Label titreLabel = new Label("Progression Histoire - Étape 1");
        
        Button facileBtn = new Button("Niveau 1 : FACILE");
        Button moyenBtn = new Button("Niveau 2 : MOYEN");
        Button difficileBtn = new Button("Niveau 3 : DIFFICILE");
        Button retourBtn = new Button("Retour au menu");

        return createSceneWithButtons(primaryStage, menuScene, titreLabel, facileBtn, moyenBtn, difficileBtn, retourBtn);
    }

    private static Scene createProfileCreationScene(Stage primaryStage, Scene menuScene) {
    Label titreLabel = new Label("Création de Profil");
    TextField nameField = new TextField();
    nameField.setPromptText("Entrez votre nom");
    nameField.setPrefWidth(300);
    nameField.setMaxWidth(300);
        Button confirmerBtn = new Button("Confirmer");
        Button retourBtn = new Button("Retour");

        VBox vbox = new VBox(20, titreLabel, nameField, confirmerBtn, retourBtn);
        vbox.setAlignment(Pos.CENTER);

        confirmerBtn.setOnAction(e -> {
            if (!nameField.getText().trim().isEmpty()) {
                Player newPlayer = new Player(nameField.getText());
                // Afficher la scène de progression après création du profil
                primaryStage.setScene(createProgressionScene(primaryStage, menuScene));
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(getScene(primaryStage, menuScene)));

        return new Scene(vbox, 1920, 1000);
    }

    private static Scene chargerProfileScene(Stage primaryStage, Scene menuScene) {

        Label titreLabel = new Label("Entrez votre nom de profil");
        TextField nameField = new TextField();
        // Limiter la largeur du TextField pour qu'il ne prenne pas toute la largeur de l'écran
        nameField.setPrefWidth(300);
        nameField.setMaxWidth(300);
        Button confirmerBtn = new Button("Confirmer");
        Button retourBtn = new Button("Retour");

        VBox vbox = new VBox(20, titreLabel, nameField, confirmerBtn, retourBtn);
        vbox.setAlignment(Pos.CENTER);
        confirmerBtn.setOnAction(e -> {
            if (!nameField.getText().trim().isEmpty()) {
                Player newPlayer = new Player(nameField.getText()); /*Faire en sorte par la quite de charger le profl plutot que de faire un new Player */
                primaryStage.setScene(createProgressionScene(primaryStage, menuScene));
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(getScene(primaryStage, menuScene)));
        
        return new Scene(vbox, 1920, 1000);
    }

    public static Scene getScene(Stage primaryStage, Scene menuScene) {
        Label titreLabel = new Label("Mode Histoire");
        
        Button chargerBtn = new Button("Charger Profil");
        Button creerBtn = new Button("Créer Profil");
        Button retourBtn = new Button("Retour au menu");

        HBox boutonBox = new HBox(15, chargerBtn, creerBtn);
        VBox vbox = new VBox(30, titreLabel, boutonBox, retourBtn);
        
        boutonBox.setAlignment(Pos.CENTER);
        vbox.setAlignment(Pos.CENTER);

        chargerBtn.setOnAction(e -> {
            /*penser a changer par la suite pour entrer en accord avec les fonctions pour gerer et controller sauvegarde*/
            // Pour l'instant rien de concret juste le menu
           // primaryStage.setScene(createProfileChargerScene(primaryStage, menuScene));
        });
        
        creerBtn.setOnAction(e -> {
            primaryStage.setScene(createProfileCreationScene(primaryStage, menuScene));
        });
        
        
        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));
        
        return new Scene(vbox, 1920, 1000);
    }

    private static Scene createSceneWithButtons(Stage primaryStage, Scene menuScene, 
        Label titreLabel, Button facileBtn, Button moyenBtn, Button difficileBtn, Button retourBtn) {
        
        HBox progressionBox = new HBox(15, facileBtn, moyenBtn, difficileBtn);
        VBox vbox = new VBox(30, titreLabel, progressionBox, retourBtn);
        
        progressionBox.setAlignment(Pos.CENTER);
        vbox.setAlignment(Pos.CENTER);

        facileBtn.setOnAction(e -> lancerNiveau(primaryStage, menuScene, "FACILE"));
        moyenBtn.setOnAction(e -> lancerNiveau(primaryStage, menuScene, "MOYEN"));
        difficileBtn.setOnAction(e -> lancerNiveau(primaryStage, menuScene, "DIFFICILE"));
        
        String niveauActuel = GestionnaireHistoire.niveauActuel; 

        moyenBtn.setDisable(niveauActuel.equals("FACILE"));
        difficileBtn.setDisable(niveauActuel.equals("FACILE") || niveauActuel.equals("MOYEN"));

        if (niveauActuel.equals("DIFFICILE")) {
            moyenBtn.setDisable(false);
            difficileBtn.setDisable(false);
        }

        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));
        
        return new Scene(vbox, 1920, 1000);
    }
}