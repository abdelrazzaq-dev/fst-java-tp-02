package exercice03;

public class Spirale {

    public static int[][] construireSpirale(int n) {
        int[][] m = new int[n][n];
        int top = 0;
        int right = n - 1;
        int bottom = n - 1;
        int left = 0;
        int cmp = 1;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                m[top][j] = cmp;
                cmp++;
            }
            top++;

            for (int j = top; j <= bottom; j++) {
                m[j][right] = cmp;
                cmp++;
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    m[bottom][j] = cmp;
                    cmp++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int j = bottom; j >= top; j--) {
                    m[j][left] = cmp;
                    cmp++;
                }
                left++;
            }
        }

        return m;
    }

    public static void afficherMarice(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.printf("%3d", m[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 3;
        int[][] matrice = construireSpirale(n);
        afficherMarice(matrice);
        
        System.out.println();
        System.out.println("___________________");
        System.out.println();

        int m = 6;
        int[][] matrice1 = construireSpirale(m);
        afficherMarice(matrice1);
    }
}
