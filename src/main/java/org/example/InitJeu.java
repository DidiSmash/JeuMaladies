package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class InitJeu {
    private static final Random rand = new Random();

    public static List<Maladie> initMaladies() {
        List<Maladie> maladies = new ArrayList<>();

        maladies.add(new Virus("Angine", 70, 1, "Mal à la gorge, fatigue"));
        maladies.add(new Virus("Grippe", 100, 4, "État grippal"));
        maladies.add(new Virus("Hépatite C", 125, 6, "Fièvre, nausées, vomissements"));
        maladies.add(new Virus("Herpès", 45, 3, "Boutons"));

        maladies.add(new Bacterie("Gastro", 100, 1, "Troubles digestifs"));
        maladies.add(new Bacterie("Rhume", 100, 4, "Mal à la gorge, fatigue, nez qui coule"));
        maladies.add(new Bacterie("Tuberculose", 125, 6, "Fièvre, douleur poitrine, fatigue"));
        maladies.add(new Bacterie("Tétanos", 125, 9, "Douleurs muscles de la mâchoire et de la nuque"));

        maladies.add(new Parasite("Poux", 20, 1, "Démangeaisons au niveau des cheveux"));
        maladies.add(new Parasite("Gale", 50, 4, "Importantes démangeaisons au niveau de la peau"));
        maladies.add(new Parasite("Ténia", 150, 6, "Perte importante de poids, Maux de ventre violents"));
        maladies.add(new Parasite("Malaria", 300, 9, "Fièvre élevée soudaine, en poussées ou constante"));

        return maladies;
    }

    public static List<Medicament> initMedicaments() {
        List<Medicament> medicaments = new ArrayList<>();

        medicaments.add(new Medicament("Amoxicilline", TypeMedicament.ANTIBIOTIQUE));
        medicaments.add(new Medicament("Bristopen", TypeMedicament.ANTIBIOTIQUE));
        medicaments.add(new Medicament("Clamoxyl", TypeMedicament.ANTIBIOTIQUE));
        medicaments.add(new Medicament("Orbénine", TypeMedicament.ANTIBIOTIQUE));

        medicaments.add(new Medicament("Aciclovir", TypeMedicament.ANTIVIRAL));
        medicaments.add(new Medicament("Iduviran", TypeMedicament.ANTIVIRAL));

        medicaments.add(new Medicament("Prioderm", TypeMedicament.ANTIPARASITAIRE));
        medicaments.add(new Medicament("Ascabiol", TypeMedicament.ANTIPARASITAIRE));
        medicaments.add(new Medicament("Fluvermal", TypeMedicament.ANTIPARASITAIRE));
        medicaments.add(new Medicament("Combantrin", TypeMedicament.ANTIPARASITAIRE));

        return medicaments;
    }

    public static List<Patient> initPatients(List<Maladie> malades) {
        List<Patient> patients = new ArrayList<>();

        String[] prenoms = {"Jean", "Marie", "Pierre", "Sophie", "Luc", "Andrée", "Michel", "Carole"};
        String[] noms = {"Dupont", "Martin", "Bernard", "Lemaire", "Durand", "Moreau", "Simon", "Laurent"};

        for (int i = 0; i < 3; i++) {
            String prenom = prenoms[rand.nextInt(prenoms.length)];
            String nom = noms[rand.nextInt(noms.length)];
            double age = 10 + rand.nextInt(70);
            double vie = 100;

            Patient patient = new Patient(prenom, nom, vie, age);

            int nbMaladies = 1 + rand.nextInt(3);
            for (int j = 0; j < nbMaladies; j++) {
                Maladie maladie = malades.get(rand.nextInt(malades.size()));

                Maladie copy = copyMaladie(maladie);
                patient.ajoutMaladie(copy);
            }

            patients.add(patient);
        }

        return patients;
    }

    private static Maladie copyMaladie(Maladie maladie) {
        if (maladie instanceof Virus v) {
            return new Virus(v.getNom(), v.getForce(), v.getDangerosite(), v.getSymptomes());
        } else if (maladie instanceof Bacterie b) {
            Bacterie copy = new Bacterie(b.getNom(), b.getForce(), b.getDangerosite(), b.getSymptomes());
            copy.setStade(b.getStade());
            return copy;
        } else if (maladie instanceof Parasite p) {
            return new Parasite(p.getNom(), p.getForce(), p.getDangerosite(), p.getSymptomes());
        }
        return null;
    }
}

