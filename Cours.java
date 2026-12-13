
package ecole;
import java.util.ArrayList;
public class Cours {
    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiants;
    public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.etudiants = new ArrayList<>();
    }
    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
    }
    public void afficherMeilleurEtudiant() {

        if (etudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit.");
            return;
        }

        Etudiant meilleur = etudiants.get(0);

        for (Etudiant e : etudiants) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }
        System.out.println("Meilleur etudiant : "
                + meilleur.getNom() + " " + meilleur.getPrenom());

        System.out.println("Moyenne : " + meilleur.calculerMoyenne());
    }
}
