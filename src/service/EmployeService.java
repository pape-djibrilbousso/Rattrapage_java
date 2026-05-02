package service;
import model.Employe;
import repository.EmployeRepository;

public class EmployeService {

    private EmployeRepository repository = new EmployeRepository();

    public void inscrireEmploye(String matricule, String nom, String prenom,
                                 String departement, double salaireBrut) {

        if (matricule == null || matricule.trim().isEmpty()) {
            System.out.println("ERREUR : Le matricule ne peut pas être vide.");
            return;
        }
        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println("ERREUR : Un employé avec le matricule " + matricule + " existe déjà.");
            return;
        }
        if (nom == null || nom.trim().isEmpty()) {
            System.out.println("ERREUR : Le nom ne peut pas être vide.");
            return;
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            System.out.println("ERREUR : Le prénom ne peut pas être vide.");
            return;
        }
        if (salaireBrut <= 0) {
            System.out.println("ERREUR : Le salaire brut doit être supérieur à 0.");
            return;
        }
        Employe e = new Employe(matricule, nom, prenom, departement, salaireBrut);
        repository.ajouter(e);
        System.out.println("✔ Employé enregistré avec succès.");
    }

    public void afficherTousLesEmployes() {
        Employe[] liste = repository.listerTous();
        if (liste.length == 0) {
            System.out.println("Aucun employé enregistré.");
            return;
        }
        for (Employe e : liste) {
            e.afficher();
        }
    }

    public void rechercherEtAfficher(String matricule) {
        Employe e = repository.rechercherParMatricule(matricule);
        if (e == null) {
            System.out.println("Aucun employé trouvé avec le matricule : " + matricule);
        } else {
            e.afficher();
        }
    }

    public void afficherStatistiques() {
        Employe[] liste = repository.listerTous();
        int total = liste.length;
        if (total == 0) {
            System.out.println("Aucun employé enregistré. Statistiques indisponibles.");
            return;
        }
        double sommeBrut = 0;
        double sommeNet  = 0;
        for (Employe e : liste) {
            sommeBrut += e.getSalaireBrut();
            sommeNet  += e.calculerSalaireNet();
        }
        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre d'employés    : " + total);
        System.out.println("Salaire brut moyen   : " + (int)(sommeBrut / total) + " F");
        System.out.println("Salaire net moyen    : " + (int)(sommeNet  / total) + " F");
        System.out.println("========================");
    }
}