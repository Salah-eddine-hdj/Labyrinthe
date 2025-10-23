Compiler le programme :

javac --release 17 --module-path ./lib --add-modules javafx.controls,javafx.fxml -d bin ./src/*.java

OU

javac -cp "$(find lib -name "*.jar" | tr "\n" ":")":bin/ -d bin/ $(find src -name "*.java")

Lancer le programme :

java --module-path ./lib --add-modules javafx.controls,javafx.fxml -cp bin view.Menu
