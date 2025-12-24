package exercice10;

public class MatriceMagique {

    public static boolean estCarreMagique(int[][] m) {
        int ref = m[0][0] + m[0][1] + m[0][2];

        for (int i = 1; i < m.length; i++) {
            int somme = 0;
            for (int j = 0; j < m.length; j++) {
                somme += m[i][j];
            }
            if (somme != ref)
                return false;
        }

        for (int i = 0; i < m.length; i++) {
            int somme = 0;
            for (int j = 0; j < m.length; j++) {
                somme += m[j][i];
            }
            if (somme != ref)
                return false;
        }

        int sommeDiagonalePrincipale = 0;
        int sommeDiagonaleSecondaire = 0;
        for (int i = 0; i < m.length; i++) {
            sommeDiagonalePrincipale += m[i][i];
            sommeDiagonaleSecondaire += m[i][m.length - 1 - i];
        }

        if (sommeDiagonalePrincipale != ref || sommeDiagonaleSecondaire != ref)
            return false;

        return true;
    }

    public static void main(String[] args) {
        int[][] magic = {
                { 8, 1, 6 },
                { 3, 5, 7 },
                { 4, 9, 2 }
        };
        System.out.println(estCarreMagique(magic)); // true

        int[][] notMagic = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        System.out.println(estCarreMagique(notMagic)); // false
    }
}
