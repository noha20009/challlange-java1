import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.printf("entrer un nombre:");
         int n =scanner.nextInt();
        for (int i = n; i >=0; i--) {

            System.out.print(i+ "");
        }
         scanner.close();
    }
}