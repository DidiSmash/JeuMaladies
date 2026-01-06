package org.example;

public class Medicament {
    private String nom;
    private TypeMedicament type;

    public Medicament(String nom, TypeMedicament type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeMedicament getType() {
        return type;
    }

    public void setType(TypeMedicament type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return nom + " (" + type + ")";
    }
}

