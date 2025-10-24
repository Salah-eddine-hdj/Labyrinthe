package model;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

    
public class ProfileManager {
    private static final String PATH = "src/data/profiles.csv";
    //on utilise une Map pour stocker les joueurs avec le nom comme clé
    //plus facile pour vérifier si un joueur existe déjà 
    private Map<String, Player> joueurs = new HashMap<>();

    public ProfileManager() {
        // Au démarrage du manager, on charge ce qui existe déjà
        //Nous permet de charger 1 seul fois le fichier 
        chargerTousLesProfils();
    }

    private void chargerTousLesProfils() {
        try (BufferedReader br = new BufferedReader(new FileReader(PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] partie = line.split(";");
                if (partie.length >= 4) {
                    String nom = partie[0];
                    int score = Integer.parseInt(partie[1]);
                    int etape = Integer.parseInt(partie[2]);
                    String niveau = partie[3];
                    Player p = new Player(nom, score, etape, niveau);
                    joueurs.put(nom, p); 
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du fichier : " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Problemes de données dans le fichier" + e.getMessage());
        }
    }

    public void sauvegarderTout() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATH))) {
            for (Player p : joueurs.values()) {
                bw.write(p.toCSV());
                bw.newLine(); // Nouvelle ligne pour le prochain joueur
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public Player getPlayer(String nom) {
        return joueurs.get(nom.toLowerCase());
    }

    // Créer ou mettre à jour un joueur
    public void savePlayerProgress(Player p) {
        joueurs.put(p.getNom().toLowerCase(), p);
        sauvegarderTout(); 
    }

    public boolean playerExists(String nom) {
        return joueurs.containsKey(nom.toLowerCase());
    }

    public String toCSV(){
        return nom + ";" + score + ";" + etapeActuelle + ";" + niveauActuelle;
    }
}
