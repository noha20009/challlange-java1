import java.util.Arrays;

class DeuxiemePlusGrand {
    public static void main(String[] args) {
        int[] tableau = {4, 5, 1, 6, 3};

        Arrays.sort(tableau);

        int deuxiemePlusGrand = tableau[tableau.length - 2];

        System.out.println("Deuxième plus grand : " + deuxiemePlusGrand);
    }
}



