package model;


public class Player {
    String nom;
    int score;

    //2 construsteurs differents un pour charger un autre pour creer un nouveau joueur
    public Player(String nom, int score){
        this.nom = nom;
        this.score = score;

    }

    public Player(String nom){
        this.nom = nom;
        this.score = 0;
    }

    public String getNom() {
        return nom;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score){
        this.score = score;
    }



    
}
