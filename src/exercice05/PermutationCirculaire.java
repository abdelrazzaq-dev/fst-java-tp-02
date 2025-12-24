package exercice05;

public class PermutationCirculaire {
    public static boolean estPermutationCirculaire(int[] t) {
        int n = t.length;
        if (n < 1)
            return false;

        boolean[] seen = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            if (t[i] < 1 || t[i] > n)
                return false;

            if (seen[t[i]])
                return false;

            seen[t[i]] = true;
        }

        int posOf1 = -1;
        for (int i = 0; i < n; i++) {
            if (t[i] == 1) {
                posOf1 = i;
                break;
            }
        }

        for (int k = 0; k < n - 1; k++) {
            int idx = (posOf1 + k) % n;

            if (t[idx] != k + 1)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {
        int[] t1 = { 1, 2, 3, 4, 5 };
        System.out.println(estPermutationCirculaire(t1));

        int[] t2 = { 3, 4, 5, 1, 2 };
        System.out.println(estPermutationCirculaire(t2));

        int[] t3 = { 3, 1, 2, 4, 5 };
        System.out.println(estPermutationCirculaire(t3));

        int[] t4 = { 1, 2, 2, 3, 4 };
        System.out.println(estPermutationCirculaire(t4));

    }

}
