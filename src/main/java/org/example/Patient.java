package org.example;

import java.util.HashSet;
import java.util.Set;

public class Patient {
    private String prenom;
    private String nom;
    private double vie;
    private double age;
    private HashSet<Maladie> lesMaladies;
    private static int nbMalades = 0;

    public Patient(String prenom, String nom, double vie, double age) {
        this.prenom = prenom;
        this.nom = nom;
        this.vie = vie;
        this.age = age;
        this.lesMaladies = new HashSet<>();
        nbMalades++;
    }

    public static int getNbMalades() {
        return nbMalades;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public double getVie() {
        return vie;
    }

    public double getAge() {
        return age;
    }

    public HashSet<Maladie> getMaladies() {
        return lesMaladies;
    }

    public void ajoutMaladie(Maladie m) {
        lesMaladies.add(m);
    }

    public boolean estMalade() {
        return lesMaladies.stream().anyMatch(m -> !m.etat());
    }

    public boolean estDecede() {
        return vie <= 0;
    }

    public void seSoigner(Medicament med) {
        HashSet<Maladie> maladiesToRemove = new HashSet<>();
        for (Maladie m : lesMaladies) {
            if (!m.etat()) {
                boolean eradiquee = m.traiter(med);
                if (eradiquee) {
                    maladiesToRemove.add(m);
                }
            }
        }
        lesMaladies.removeAll(maladiesToRemove);
    }

    public boolean subirMaladie() {
        double totalDegats = 0;

        HashSet<Maladie> maladiesToRemove = new HashSet<>();
        for (Maladie m : lesMaladies) {
            if (m.etat()) {
                maladiesToRemove.add(m);
            } else {
                totalDegats += m.evolue();
            }
        }
        lesMaladies.removeAll(maladiesToRemove);

        if (age < 15) {
            totalDegats *= 1.25;
        } else if (age > 65) {
            totalDegats *= 1.33;
        }

        vie -= totalDegats;

        return estDecede();
    }

    public void vieillir() {
        age += 1;
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (Âge: " + (int)age + ", Vie: " + String.format("%.2f", vie) + ")";
    }
}

