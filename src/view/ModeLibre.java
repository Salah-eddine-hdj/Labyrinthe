package view;

import controller.GameController;
import javafx.geometry.Insets; 
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*; 
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.labyrinthe.Labyrinthe;
import model.labyrinthe.PerfectLabyrinthe; 

public class ModeLibre {

    public static Scene getScene(Stage primaryStage, Scene menuScene) {
        
        // --- 1. Choix du Type de Labyrinthe ---
        Label typeLabel = new Label("Choisir le type de labyrinthe :");
        
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton randomRadio = new RadioButton("Aleatoire "); 
        RadioButton perfectRadio = new RadioButton("Parfait ");
        
        randomRadio.setToggleGroup(typeGroup);
        perfectRadio.setToggleGroup(typeGroup);
        randomRadio.setSelected(true);
        
        HBox radioButtons = new HBox(40, randomRadio, perfectRadio);
        radioButtons.setAlignment(Pos.CENTER);

        // --- 2. Options Communes (Hauteur, Largeur) ---
        Label hauteurLabel = new Label("Hauteur :");
        TextField hauteurField = new TextField("21");
        hauteurField.setPrefWidth(100);
        hauteurField.setAlignment(Pos.CENTER);
        
        Label largeurLabel = new Label("Largeur :");
        TextField largeurField = new TextField("41");
        largeurField.setPrefWidth(100);
        largeurField.setAlignment(Pos.CENTER);

        HBox commonDimensions = new HBox(30, hauteurLabel, hauteurField, largeurLabel, largeurField);
        commonDimensions.setAlignment(Pos.CENTER);
        
        // --- 3. Options Aléatoires (Murs) ---
        Label pourcentMurLabel = new Label("Pourcentage de murs (0-100%) :");
        TextField pourcentMurField = new TextField("40");
        pourcentMurField.setPrefWidth(120);
        pourcentMurField.setAlignment(Pos.CENTER);

        VBox randomOptions = new VBox(15, pourcentMurLabel, pourcentMurField);
        randomOptions.setAlignment(Pos.CENTER);
        
        // --- 4. Options Parfaites (Distance Min) ---
        Label minDistanceLabel = new Label("Distance min (facultatif) :");
        TextField minDistanceField = new TextField("10");
        minDistanceField.setPrefWidth(120);
        minDistanceField.setAlignment(Pos.CENTER);

        VBox perfectOptions = new VBox(15, minDistanceLabel, minDistanceField);
        perfectOptions.setAlignment(Pos.CENTER);
        
        // --- 5. Conteneur Dynamique ---
        VBox optionsContainer = new VBox();
        optionsContainer.setAlignment(Pos.CENTER);
        optionsContainer.getChildren().addAll(randomOptions, commonDimensions);

        typeGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            optionsContainer.getChildren().clear();
            if (randomRadio.isSelected()) {
                optionsContainer.getChildren().add(randomOptions);
            } else if (perfectRadio.isSelected()) {
                optionsContainer.getChildren().add(perfectOptions);
            }
            VBox spacer = new VBox();
            spacer.setMinHeight(20);
            optionsContainer.getChildren().addAll(spacer, commonDimensions);
        });
        
        // --- 6. Checkbox Vue ---
        CheckBox checkboxVue = new CheckBox("Vue limitee");
        boolean[] vueLimitee = { false };

        checkboxVue.selectedProperty().addListener((obs, oldValue, newValue) -> {
            vueLimitee[0] = newValue;
        });

        // --- 7. Boutons ---
        Button validerButton = new Button("Lancer la simulation");
        validerButton.getStyleClass().add("button");
        validerButton.getStyleClass().add("premier-bouton"); // AJOUT : Style de coin supérieur arrondi
        validerButton.setPrefWidth(500); 
        validerButton.setPrefHeight(65);

        Button retourBtn = new Button("Retour au menu");
        retourBtn.getStyleClass().add("quitter-button");
        retourBtn.setPrefWidth(500);
        retourBtn.setPrefHeight(65);
        
        VBox errorContainer = new VBox(); 
        errorContainer.setAlignment(Pos.CENTER);
        
        // --- 8. Logique de Validation ---
        validerButton.setOnAction(e -> {
            errorContainer.getChildren().clear();
            Labyrinthe labyrinthe = null;
            
            try {
                if(largeurField.getText().trim().isEmpty() || hauteurField.getText().trim().isEmpty()) 
                    throw new NumberFormatException("Dimensions manquantes");

                int largeur = Integer.parseInt(largeurField.getText().trim());
                int hauteur = Integer.parseInt(hauteurField.getText().trim());

                if (randomRadio.isSelected()) {
                    String textMur = pourcentMurField.getText().replace("%", "").replace(",", ".").trim();
                    double pourcentMur = textMur.isEmpty() ? 0.4 : Double.parseDouble(textMur);

                    if (pourcentMur <= 0 || pourcentMur >= 100) {
                        throw new NumberFormatException("Le pourcentage doit être entre 1 et 99.");
                    }
                    if (pourcentMur > 1) pourcentMur = pourcentMur / 100.0;
                    
                    labyrinthe = new Labyrinthe(largeur, hauteur, pourcentMur);
                
                } else if (perfectRadio.isSelected()) {
                    String textDist = minDistanceField.getText().trim();
                    int minDistance = textDist.isEmpty() ? 1 : Integer.parseInt(textDist);
                    labyrinthe = new PerfectLabyrinthe(largeur, hauteur, minDistance);
                }
                
                GameController controller = new GameController(labyrinthe, 0);
                controller.demarerPartie();

                primaryStage.setScene(NiveauLibre.getScene(primaryStage, menuScene, labyrinthe, controller, vueLimitee[0]));

            } catch (NumberFormatException ex) {
                Label erreurLabel = new Label("Erreur : Verifiez que les champs contiennent des nombres valides.");
                errorContainer.getChildren().add(erreurLabel);
            } catch (Exception ex) {
                Label erreurLabel = new Label("Impossible de creer le labyrinthe avec ces parametres.");
                errorContainer.getChildren().add(erreurLabel);
                ex.printStackTrace();
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));        
        VBox vBoxPrincipal = new VBox(25, 
            typeLabel, 
            radioButtons, 
            optionsContainer, 
            checkboxVue, 
            validerButton, 
            retourBtn, 
            errorContainer
        );
        vBoxPrincipal.setAlignment(Pos.CENTER);
        
        vBoxPrincipal.setPadding(new Insets(40, 50, 40, 50));
        vBoxPrincipal.setMaxWidth(900);
        vBoxPrincipal.setMaxHeight(800);
        vBoxPrincipal.getStyleClass().add("menu-vbox");

        StackPane root = new StackPane(vBoxPrincipal);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 1920, 1000);
        scene.getStylesheets().add(ModeLibre.class.getResource("/ressources/starwars.css").toExternalForm());

        return scene;
    }
}