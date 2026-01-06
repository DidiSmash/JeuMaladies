package org.example;

public class Parasite extends Maladie {

    public Parasite(String nom, int force, int dangerosite, String symptomes) {
        super(nom, force, dangerosite, symptomes);
    }

    @Override
    public int evolue() {
        return 3;
    }

    @Override
    public boolean traiter(Medicament med) {
        if (med.getType() == TypeMedicament.ANTIPARASITAIRE) {
            force = 0;
        } else {
            force -= 20;
        }
        return etat();
    }
}

