package org.example;

public class Virus extends Maladie {

    public Virus(String nom, int force, int dangerosite, String symptomes) {
        super(nom, force, dangerosite, symptomes);
    }

    @Override
    public int evolue() {
        int augmentation = (force / 25) * 2;
        force += augmentation;

        int degats = (int) ((force / 10.0) * dangerosite);
        return degats;
    }

    @Override
    public boolean traiter(Medicament med) {
        switch (med.getType()) {
            case ANTIVIRAL:
                force -= 10;
                break;
            case ANTIBIOTIQUE:
                force -= 1;
                break;
            case ANTIPARASITAIRE:
                // Aucun effet
                break;
        }
        return etat();
    }
}

