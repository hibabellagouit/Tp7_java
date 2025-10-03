package TP7_1;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== TP Étudiants/Filières ===");

        Filiere info = new Filiere("Informatique");

        Etudiant e1 = new Etudiant("El Idrissi", "Mohamed");
        Etudiant e2 = new Etudiant("Bentaleb", "Fatima");

        info.ajouterEtudiant(e1);
        info.ajouterEtudiant(e2);

        info.afficherEtudiants();
    }
}
