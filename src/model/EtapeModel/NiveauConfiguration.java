package model.EtapeModel;

public class NiveauConfiguration {

    private final String difficulte;
    private final int largeur;
    private final int hauteur;
    private final double pourcentageMur;
    

    public NiveauConfiguration(String difficulte, int largeur, int hauteur, double pourcentageMur) {
        this.difficulte = difficulte;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public String getDifficulte() {
        return difficulte;
    }

    public double getPourcentageMur() {
        return pourcentageMur;
    }

}