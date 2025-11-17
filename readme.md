SAE 3.3 - Labyrinthe Groupe 5

## Investissement dans le projet :

Isshak Abdelali :
Illies Arkou :
Salah-Eddine Houaidji :
Anthony Cardoso Moreira :
Alban Sonneville :

## Lancement du programme :

mvn clean compile javafx:run

## Lancement du programme :

Compiler le programme :

javac --release 17 --module-path ./lib --add-modules javafx.controls,javafx.fxml -d bin ./src/\*.java

OU

javac -cp "$(find lib -name "_.jar" | tr "\n" ":")":bin/ -d bin/ $(find src -name "_.java")

Lancer le programme :

java --module-path ./lib --add-modules javafx.controls,javafx.fxml -cp bin view.Menu

## Structure de données pour les labyrinthe :

Labyrinthe générés aléatoirement :

Nous avons mis en place un Modele Vue Controler
avec chaque partie découpée dans chaque dossier du même nom,
controller -> pour les controller
model -> pour le model dans m'interface LabyrintheObservateur
view -> pour la vue dans chaque fichier niveau.java
