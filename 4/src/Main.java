import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int choix=0;
        double solde = 500;
        while(choix!=4){
            System.out.println("===menu===");
            System.out.println("1. Consulter le solde");
            System.out.println("2. Dépôt");
            System.out.println("3. Retrait");
            System.out.println("4. quitter");
            System.out.println(" votre choix:");
            choix = scanner.nextInt();

            switch(choix){
                case 1:
                    System.out.println("Consulter le solde");
                    break;
                case 2:
                    System.out.println("Dépôt");
                    double depot = scanner.nextDouble();
                    if (depot > 0) {
                        solde += depot;
                        System.out.println("Dépôt de " + depot + " effectué avec succès !");
                    } else {
                        System.out.println("Montant invalide !");
                    }
                    break;
                case 3:
                    System.out.println("Retrait");
                    double retrait = scanner.nextDouble();
                    if (retrait > 0 && retrait <= solde) {
                        solde -= retrait;
                        System.out.println("Retrait de " + retrait + "  effectué avec succès !");
                    } else if (retrait > solde) {
                        System.out.println("Solde insuffisant !");
                    } else {
                        System.out.println("Montant invalide !");
                    }
                    break;
                case 4:
                System.out.println("quitter");
                break;
                default:
                    System.out.println("Choix invalide !");
                    break;

            }
            System.out.println();

        }

     scanner.close();


    }
}