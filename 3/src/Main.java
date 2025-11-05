 import java.util.Random;
 import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int nombreMyster = random.nextInt(10) + 1;
        int essai = 0;
        System.out.println("deviner un nombre entre 0 et 10");
        int exemple = -1;
        while (exemple != nombreMyster) {
            System.out.print("votre reponse:");
            exemple = scanner.nextInt();
            essai++;
            if (exemple > nombreMyster) {
                System.out.println("Trop grand ! Essayez encore.");
            } else if (exemple < nombreMyster) {
                System.out.println("Trop petit ! Essayez encore.");
            } else {
                System.out.println("bravo vous avez trouver en "  + essai +  "essai");
            }
        }
        scanner.close();
    }
}