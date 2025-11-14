package model;

import java.util.Iterator;

import model.labyrinthe.CellType;

public class Cells {
    public int x;
    public int y;
    private CellType type;

    public Cells(int x, int y) {
        this.x = x;
        this.y = y;
        this.type = CellType.VIDE;
    }

    public boolean isWall() {
        return type == CellType.MUR;
    }

    public void setWall(boolean isWall) {
        this.type = isWall ? CellType.MUR : CellType.VIDE;
    }

    public void setExit(boolean isExit) {
        this.type = isExit ? CellType.SORTIE : CellType.VIDE;
    }

    public boolean isExit() {
        return this.type == CellType.SORTIE;
    }

    public boolean canAccess() {
        return !isWall();
    }

    public boolean isJoueur() {
        return type == CellType.JOUEUR;
    }

    /**
     * Only usable for labyrinthe object
     * 
     * @return
     */
    public void setJoueur(boolean joueur) {
        this.type = joueur ? CellType.JOUEUR : CellType.VIDE;
    }

    public boolean isPath() {
        return type == CellType.CHEMIN;
    }

    public void setPath(boolean isPath) {
        this.type = isPath ? CellType.CHEMIN : CellType.VIDE;
    }

    public CellType getType() {
        return this.type;
    }

    public boolean isEmpty() {
        return this.type == CellType.VIDE;
    }

    public boolean isAvailableForWall() {
        return this.type != CellType.MUR && this.type != CellType.JOUEUR && this.type != CellType.SORTIE;
    }
}
