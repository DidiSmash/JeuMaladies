package org.example;

public abstract class Maladie {
    protected String nom;
    protected int force;
    protected int dangerosite;
    protected String symptomes;

    public Maladie(String nom, int force, int dangerosite, String symptomes) {
        this.nom = nom;
        this.force = force;
        this.dangerosite = dangerosite;
        this.symptomes = symptomes;
    }

    public boolean etat() {
        return force <= 0;
    }

    public String getNom() {
        return nom;
    }

    public int getForce() {
        return force;
    }

    public void setForce(int force) {
        this.force = force;
    }

    public int getDangerosite() {
        return dangerosite;
    }

    public String getSymptomes() {
        return symptomes;
    }

    public abstract int evolue();

    public abstract boolean traiter(Medicament med);

    @Override
    public String toString() {
        return nom + " (Force: " + force + ", Dangerosité: " + dangerosite + ")";
    }
}

