import java.util.Arrays;

public class RotationDroite {
    public static void main(String[] args) {
        int[] tableau = {1, 2, 3, 4, 5};
        int dernier = tableau[tableau.length - 1];
        for (int i = tableau.length - 1; i > 0; i--) {
            tableau[i] = tableau[i - 1];
        }
        tableau[0] = dernier;
        System.out.println(Arrays.toString(tableau));
    }
}
