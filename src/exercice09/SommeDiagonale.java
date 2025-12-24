package exercice09;

public class SommeDiagonale {
    public static int differenceDiagonales(int[][] m) {
        int n = m.length;

        int sommePrincipale = 0;
        int sommeSecondaire = 0;

        for (int i = 0; i < n; i++) {
            if (m[i].length != n) {
                System.out.println("Matrice non carrée");
                return -1;
            }
        }

        for (int i = 0; i < n; i++) {
            sommePrincipale += m[i][i];
            sommeSecondaire += m[i][n - 1 - i];
        }

        int diff = Math.abs(sommePrincipale - sommeSecondaire);

        System.out.println("Diagonale principale: " + sommePrincipale);
        System.out.println("Diagonale secondaire: " + sommeSecondaire);
        System.out.println("Différence absolue: " + diff);

        return diff;
    }

    public static void main(String[] args) {
        int[][] m1 = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        differenceDiagonales(m1); // 0

        System.out.println();

        int[][] m2 = {
                { -1, 2 },
                { 3, -4 }
        };
        differenceDiagonales(m2); // Should sho 10
    }
}
