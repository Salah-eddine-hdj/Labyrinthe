Compiler le programme :

javac --release 17 --module-path ./lib --add-modules javafx.controls,javafx.fxml -d out ./src/*.java

Lancer le programme :

java --module-path ./lib --add-modules javafx.controls,javafx.fxml -cp out Vue.Menu
