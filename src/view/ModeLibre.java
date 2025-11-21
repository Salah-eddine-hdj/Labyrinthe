package view;

import controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*; // Utilisé pour RadioButton, ToggleGroup
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.labyrinthe.Labyrinthe;
import model.labyrinthe.PerfectLabyrinthe; // Nouvel Import
// import javafx.scene.control.CheckBox; // Déjà inclus via control.*

public class ModeLibre {

    public static Scene getScene(Stage primaryStage, Scene menuScene) {

        // --- 1. Choix du Type de Labyrinthe ---
        Label typeLabel = new Label("Choisir le type de labyrinthe :");
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton randomRadio = new RadioButton("Aléatoire ");
        RadioButton perfectRadio = new RadioButton("Parfait ");
        randomRadio.setToggleGroup(typeGroup);
        perfectRadio.setToggleGroup(typeGroup);
        randomRadio.setSelected(true); // Sélection par défaut

        HBox radioButtons = new HBox(30, randomRadio, perfectRadio);
        radioButtons.setAlignment(Pos.CENTER);


        // --- 2. Options Communes (Hauteur, Largeur) ---
        Label hauteurLabel = new Label("Hauteur :");
        TextField hauteurField = new TextField("");
        hauteurField.setMaxWidth(100);
        
        Label largeurLabel = new Label("Largeur :");
        TextField largeurField = new TextField("");
        largeurField.setMaxWidth(100);

        HBox commonDimensions = new HBox(30, hauteurLabel, hauteurField, largeurLabel, largeurField);
        commonDimensions.setAlignment(Pos.CENTER);
        
        
        // --- 3. Options Aléatoires (Murs) ---
        Label pourcentMurLabel = new Label("Pourcentage de murs (0 à 100%) :");
        TextField pourcentMurField = new TextField("");
        pourcentMurField.setMaxWidth(100);
        VBox randomOptions = new VBox(10, pourcentMurLabel, pourcentMurField);
        randomOptions.setAlignment(Pos.CENTER);
        
        
        // --- 4. Options Parfaites (Distance Min) ---
        Label minDistanceLabel = new Label("Distance minimale (chemin le plus court) :");
        TextField minDistanceField = new TextField("");
        minDistanceField.setMaxWidth(100);
        VBox perfectOptions = new VBox(10, minDistanceLabel, minDistanceField);
        perfectOptions.setAlignment(Pos.CENTER);

        
        // --- 5. Conteneur Dynamique ---
        VBox optionsContainer = new VBox(20, randomOptions, commonDimensions);
        optionsContainer.setAlignment(Pos.CENTER);

        // Logique d'affichage dynamique des options
        typeGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            optionsContainer.getChildren().clear();
            optionsContainer.getChildren().add(commonDimensions);
            if (randomRadio.isSelected()) {
                optionsContainer.getChildren().add(0, randomOptions);
            } else if (perfectRadio.isSelected()) {
                optionsContainer.getChildren().add(0, perfectOptions);
            }
        });
        
        
        // --- 6. Autres Contrôles et Boutons ---
        CheckBox checkboxVue = new CheckBox("Vue limitée");
        boolean[] vueLimitee = { false };

        checkboxVue.selectedProperty().addListener((obs, oldValue, newValue) -> {
            vueLimitee[0] = newValue;
        });

        Button validerButton = new Button("Créer le labyrinthe");
        Button retourBtn = new Button("Retour au menu");
        
        VBox errorContainer = new VBox(); // Conteneur pour les messages d'erreur
        errorContainer.setAlignment(Pos.CENTER);
        
        
        // --- 7. Logique du Bouton Valider ---
        validerButton.setOnAction(e -> {
            errorContainer.getChildren().clear();
            Labyrinthe labyrinthe = null;
            
            try {
                int largeur = Integer.parseInt(largeurField.getText());
                int hauteur = Integer.parseInt(hauteurField.getText());

                if (randomRadio.isSelected()) {
                    // Création du Labyrinthe ALÉATOIRE (Cell-based)
                    double pourcentMur = Double.parseDouble(pourcentMurField.getText().replace("%", "").replace(",", "."));

                    if (pourcentMur <= 0 || pourcentMur >= 100) {
                        throw new NumberFormatException("Le pourcentage de murs doit être entre 0 et 100.");
                    }
                    labyrinthe = new Labyrinthe(largeur, hauteur, pourcentMur / 100.0);
                
                } else if (perfectRadio.isSelected()) {
                    // Création du Labyrinthe PARFAIT (Wall-based)
                    int minDistance = Integer.parseInt(minDistanceField.getText());
                    
                    if (minDistance < 1 || minDistance > (largeur * hauteur)) {
                         throw new NumberFormatException("La distance doit être entre 1 et la taille maximale du labyrinthe.");
                    }
                    labyrinthe = new PerfectLabyrinthe(largeur, hauteur, minDistance);
                }
                
                // Si la création réussit
                GameController controller = new GameController(labyrinthe, 0);
                controller.demarerPartie();

                primaryStage.setScene(NiveauLibre.getScene(primaryStage, menuScene, labyrinthe, controller, vueLimitee[0]));

            } catch (NumberFormatException ex) {
                Label erreurLabel = new Label("Erreur de saisie : Veuillez entrer des nombres valides et respecter les limites.");
                erreurLabel.setTextFill(Color.RED);
                errorContainer.getChildren().add(erreurLabel);
            } catch (Exception ex) {
                Label erreurLabel = new Label("Erreur lors de la création du labyrinthe : " + ex.getMessage());
                erreurLabel.setTextFill(Color.RED);
                errorContainer.getChildren().add(erreurLabel);
                ex.printStackTrace();
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));

        // --- 8. Assemblage Final ---
        VBox vBoxPrincipal = new VBox(20, typeLabel, radioButtons, optionsContainer, checkboxVue, validerButton, retourBtn, errorContainer);
        vBoxPrincipal.setAlignment(Pos.CENTER);

        return new Scene(vBoxPrincipal, 1920, 1000);
    }
}