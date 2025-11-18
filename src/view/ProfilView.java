package view;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import controller.GestionnaireHistoire;
import model.Player; 

public class ProfilView {/*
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
            String name = nameField.getText().trim();
            if (!name.isEmpty()) {
                Player newPlayer = new Player(name); 
                //faire en sorte d'attribuer dans le csv le niveau au joueur 
                GestionnaireHistoire gestionnaire = new GestionnaireHistoire(0);
                System.out.println("Création du profil: " + name);
                primaryStage.setScene(ModeHistoire.getScene(primaryStage, menuScene, gestionnaire));
            }
        });
        retourBtn.setOnAction(e -> primaryStage.setScene(ProfilView.getScene(primaryStage, menuScene)));

        return new Scene(vbox, 1920, 1000);
    }*/
    /*private static Scene chargerProfileScene(Stage primaryStage, Scene menuScene) {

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
                Player newPlayer = new Player(nameField.getText()); //Faire en sorte par la quite de charger le profl plutot que de faire un new Player
                primaryStage.setScene(createProgressionScene(primaryStage, menuScene));
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(getScene(primaryStage, menuScene)));
        
        return new Scene(vbox, 1920, 1000);
    }
    */
   /*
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
            // Pour l'instant rien de concret juste le menu
           // primaryStage.setScene(createProfileChargerScene(primaryStage, menuScene));
        });
        
        creerBtn.setOnAction(e -> {
            primaryStage.setScene(createProfileCreationScene(primaryStage, menuScene));
        });
        
        
        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));
        
        return new Scene(vbox, 1920, 1000);
    }
*/
}