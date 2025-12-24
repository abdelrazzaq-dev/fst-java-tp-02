package exercice08;

public class Absents {

    public static void afficherElementsManquants(int[] t) {
        int n = t.length;

        boolean[] vu = new boolean[n + 1];

        for (int i : t) {
            if (i >= 1 && i <= n) {
                vu[i] = true;
            }
        }

        System.out.print("Numeros absents: ");
        for (int i = 1; i < vu.length; i++) {
            if (!vu[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        afficherElementsManquants(new int[] { 1, 3, 3, 5 }); // 2, 4
        afficherElementsManquants(new int[] { 1, 2, 3, 4 }); // nothing
        afficherElementsManquants(new int[] { 4, 2, 2, 1, 5 }); // 3
    }

}
