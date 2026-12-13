
package ecole;
public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salem", "ali@gmail.com", "E001");

        Etudiant e2 = new Etudiant(
            "Sara", "Mansour", "sara@gmail.com", "E002");

        e1.ajouterNote(14);
        e1.ajouterNote(16);

        e2.ajouterNote(12);
        e2.ajouterNote(15);

        Enseignant p1 = new Enseignant(
            "Ahmed", "Trabelsi", "ahmed@gmail.com",
            "Informatique", 20);

        Enseignant p2 = new Enseignant(
            "Meriem", "Ali", "meriem@gmail.com",
            "Gestion", 15);

        Personne[] personnes = {e1, e2, p1, p2};

        System.out.println("===== LISTE DES PERSONNES =====");

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("------------------------");
        }

        System.out.println("===== BONUS : GESTION DU COURS =====");

        Cours cours = new Cours("Programmation Java", p1);

        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        cours.afficherMeilleurEtudiant();
    }
}