package model;


public class Player {
    private String nom;
    private int score;
    private int etapeActuelle;
    private String niveauActuelle;

    //2 construsteurs differents un pour charger un autre pour creer un nouveau joueur
    public Player(String nom, int score, int etapeActuelle, String niveauActuelle){
       if(nom == null || nom.isEmpty()){
            throw new IllegalArgumentException("Le nom du joueur ne peut pas être vide.");
        }
        this.nom =nom.trim();
        this.score = Math.max(0, score);
        this.etapeActuelle = Math.max(1, etapeActuelle); /*On prend la plus haute valeur comme pour score*/ 
        if(niveauActuelle == null || niveauActuelle.isEmpty()){
            this.niveauActuelle = "FACILE";
        }
        this.niveauActuelle =niveauActuelle;
    }

    public Player(String nom){
        this.nom = nom.trim();
        this.score = 0;
        this.etapeActuelle = 1;
        this.niveauActuelle = "FACILE";
    }

    public String getNom() {
        return nom;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score){
        if(score < 0){
            throw new IllegalArgumentException("Le score ne peut pas être négatif.");
        }
        this.score = score;
    }

    public int getEtapeActuelle(){
        return etapeActuelle;
    }

    public String getNiveauActuelle(){
        return niveauActuelle;
    }

    public String toCSV(){
        return this.nom + ";" + this.score + ";" + this.etapeActuelle + ";" + this.niveauActuelle;
    }


    
}
