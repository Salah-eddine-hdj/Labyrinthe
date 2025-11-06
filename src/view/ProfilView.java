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
}