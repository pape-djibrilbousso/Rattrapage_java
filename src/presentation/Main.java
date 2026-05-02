package presentation;
import service.EmployeService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeService service = new EmployeService();
        Scanner scanner = new Scanner(System.in);
        int choix;
        do {
            System.out.println("\n===== GESTION DES EMPLOYÉS =====");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé par matricule");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.println("================================");
            
            System.out.print("Votre choix : ");
            if (!scanner.hasNextInt()) {
                System.out.println("ERREUR : Veuillez entrer un nombre valide.");
                scanner.next(); 
                choix = 0;
                continue;
            }
            choix = scanner.nextInt();
            scanner.nextLine(); 
            switch (choix) {
                case 1:
                    System.out.println("=== Ajout d'un employé ===");
                    System.out.print("Matricule   : ");
                    String matricule = scanner.nextLine();
                    System.out.print("Nom         : ");
                    String nom = scanner.nextLine();
                    System.out.print("Prénom      : ");
                    String prenom = scanner.nextLine();
                    System.out.print("Département : ");
                    String dept = scanner.nextLine();
                    System.out.print("Salaire brut: ");
                    double salaire = scanner.nextDouble();
                    scanner.nextLine();
                    service.inscrireEmploye(matricule, nom, prenom, dept, salaire);
                    break;
                case 2:
                    service.afficherTousLesEmployes();
                    break;
                case 3:
                    System.out.println("=== Recherche ===");
                    System.out.print("Matricule à rechercher : ");
                    String mat = scanner.nextLine();
                    service.rechercherEtAfficher(mat);
                    break;
                case 4:
                    service.afficherStatistiques();
                    break;
                case 5:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("ERREUR : Choix invalide. Veuillez choisir entre 1 et 5.");
            }
        } while (choix != 5);
        scanner.close();
    }
}