package org.example;

import java.util.List;
import java.util.Scanner;

public class Jeu {
    private List<Patient> patients;
    private List<Medicament> medicaments;
    private List<Maladie> maladieBD;
    private Scanner scanner;
    private int tour;

    public Jeu() {
        this.maladieBD = InitJeu.initMaladies();
        this.medicaments = InitJeu.initMedicaments();
        this.patients = InitJeu.initPatients(maladieBD);
        this.scanner = new Scanner(System.in);
        this.tour = 0;
    }

    public void demarrer() {
        System.out.println("Bienvenue au JEU DES MALADIES");

        afficherIntroduction();

        boolean jeuTermine = false;

        while (!jeuTermine) {
            tour++;
            System.out.println("\n" + "═".repeat(50));
            System.out.println("TOUR " + tour);
            System.out.println("═".repeat(50));

            afficherEtatPatients();

            for (Patient p : patients) {
                if (p.estDecede()) {
                    afficherDeces(p);
                    jeuTermine = true;
                    break;
                }
            }

            if (jeuTermine) break;

            boolean tousGuéris = patients.stream().noneMatch(Patient::estMalade);
            if (tousGuéris) {
                afficherVictoire();
                jeuTermine = true;
                break;
            }

            choisirTraitement();

            affecterDegats();
            vieillirPatients();
        }

        fermer();
    }

    private void afficherIntroduction() {
        System.out.println("Patients à traiter :");
        for (Patient p : patients) {
            System.out.println("\n" + p);
            System.out.println("Âge: " + (int)p.getAge() + " ans");
            if (p.estMalade()) {
                System.out.println("Maladies:");
                for (Maladie m : p.getMaladies()) {
                    if (!m.etat()) {
                        System.out.println(" - " + m.getNom() + " (Force: " + m.getForce() + ")");
                        System.out.println("Symptômes: " + m.getSymptomes());
                    }
                }
            } else {
                System.out.println("Aucune maladie active");
            }
        }
    }

    private void afficherEtatPatients() {
        System.out.println("\nÉTAT DES PATIENTS:");
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            System.out.println("\n[" + (i + 1) + "] " + p);

            if (p.estMalade()) {
                System.out.println("Status: MALADE");
                System.out.println("Maladies:");
                for (Maladie m : p.getMaladies()) {
                    if (!m.etat()) {
                        System.out.println("- " + m.getNom() + " (Force: " + m.getForce() + ")");
                        if (m instanceof Bacterie) {
                            System.out.println("Stade: " + ((Bacterie)m).getStade());
                        }
                    }
                }
            } else {
                System.out.println("Status: SAIN");
            }
        }
    }

    private void choisirTraitement() {
        System.out.println("\nSÉLECTION DU TRAITEMENT");
        System.out.println("─".repeat(50));

        System.out.println("\nMédicaments disponibles:");
        for (int i = 0; i < medicaments.size(); i++) {
            Medicament med = medicaments.get(i);
            System.out.println("  [" + (i + 1) + "] " + med);
        }

        System.out.println("\n[0] Passer le tour");

        System.out.print("\nChoisissez un médicament (0-" + medicaments.size() + "): ");
        int choixMed = obtenirEntree(0, medicaments.size());

        if (choixMed == 0) {
            System.out.println("Tour passé, évolution des maladies...");
            return;
        }

        Medicament medChoisi = medicaments.get(choixMed - 1);

        System.out.println("\nPatients malades:");
        int idx = 0;
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            if (p.estMalade()) {
                idx++;
                System.out.println("[" + idx + "] " + p.getPrenom() + " " + p.getNom());
            }
        }

        System.out.print("Choisissez un patient (1-" + idx + "): ");
        int choixPatient = obtenirEntree(1, idx);

        int patientIdx = 0;
        for (Patient p : patients) {
            if (p.estMalade()) {
                patientIdx++;
                if (patientIdx == choixPatient) {
                    System.out.println("\nAdministration de " + medChoisi.getNom() + " à " + p.getPrenom());
                    p.seSoigner(medChoisi);

                    if (!p.estMalade()) {
                        System.out.println(p.getPrenom() + " est maintenant sain!");
                    }
                    break;
                }
            }
        }
    }

    private void affecterDegats() {
        System.out.println("\nÉVOLUTION DES MALADIES");
        System.out.println("─".repeat(50));

        for (Patient p : patients) {
            if (p.estMalade()) {
                System.out.println("\n  " + p.getPrenom() + " " + p.getNom() + ":");
                double vieAvant = p.getVie();

                p.subirMaladie();

                double degats = vieAvant - p.getVie();
                if (degats > 0) {
                    System.out.println("Dégâts: -" + String.format("%.2f", degats) + " PV");
                    System.out.println("Vie restante: " + String.format("%.2f", p.getVie()) + " PV");
                }
            }
        }
    }

    private void vieillirPatients() {
        for (Patient p : patients) {
            p.vieillir();
        }
    }

    private void afficherVictoire() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("VICTOIRE!");
        System.out.println("═".repeat(50));
        System.out.println("\nTous les patients sont guéris!");
        System.out.println("Nombre de tours: " + tour);
    }

    private void afficherDeces(Patient patient) {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("DÉFAITE!");
        System.out.println("═".repeat(50));
        System.out.println("\n" + patient.getPrenom() + " " + patient.getNom() + " est décédé!");
        System.out.println("Nombre de tours avant la défaite: " + tour);
    }

    private int obtenirEntree(int min, int max) {
        int entree = -1;
        while (entree < min || entree > max) {
            try {
                entree = Integer.parseInt(scanner.nextLine().trim());
                if (entree < min || entree > max) {
                    System.out.print("Entrée invalide. Réessayez: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrée invalide. Réessayez: ");
            }
        }
        return entree;
    }

    private void fermer() {
        scanner.close();
        System.out.println("\nJeu terminé. Au revoir!");
    }

    public static void main(String[] args) {
        Jeu jeu = new Jeu();
        jeu.demarrer();
    }
}

