package org.example;

import java.util.Random;

public class Bacterie extends Maladie {
    private StageBacterie stade;
    private static final Random rand = new Random();

    public Bacterie(String nom, int force, int dangerosite, String symptomes) {
        super(nom, force, dangerosite, symptomes);
        StageBacterie[] stages = StageBacterie.values();
        this.stade = stages[rand.nextInt(stages.length)];
    }

    public StageBacterie getStade() {
        return stade;
    }

    public void setStade(StageBacterie stade) {
        this.stade = stade;
    }

    @Override
    public int evolue() {
        System.out.println("Bacterie");
        if (rand.nextBoolean()) {
            force += 5;
        } else {
            switch (stade) {
                case BENIN:
                    stade = StageBacterie.MODERE;
                    break;
                case MODERE:
                    stade = StageBacterie.DANGEREUX;
                    break;
                case DANGEREUX:
                    stade = StageBacterie.SEVERE;
                    break;
                case SEVERE:
                    force += 5;
                    break;
            }
        }

        double pourcentage = switch (stade) {
            case BENIN -> 0.20;
            case MODERE -> 0.30;
            case DANGEREUX -> 0.70;
            case SEVERE -> 0.90;
        };

        int degats = (int) Math.round(force * pourcentage);
        return degats;
    }

    @Override
    public boolean traiter(Medicament med) {
        switch (stade) {
            case BENIN:
                if (med.getType() == TypeMedicament.ANTIBIOTIQUE) {
                    force = 0;
                } else if (med.getType() == TypeMedicament.ANTIVIRAL) {
                    force -= 10;
                }
                break;
            case MODERE:
                if (med.getType() == TypeMedicament.ANTIBIOTIQUE) {
                    force -= 10;
                } else if (med.getType() == TypeMedicament.ANTIVIRAL) {
                    force -= 3;
                }
                break;
            case DANGEREUX:
                if (med.getType() == TypeMedicament.ANTIBIOTIQUE) {
                    stade = StageBacterie.MODERE;
                }
                break;
            case SEVERE:
                if (med.getType() == TypeMedicament.ANTIBIOTIQUE) {
                    force -= 5;
                }
                break;
        }
        return etat();
    }

    @Override
    public String toString() {
        return nom + " (Force: " + force + ", Dangerosité: " + dangerosite + ", Stade: " + stade + ")";
    }
}

