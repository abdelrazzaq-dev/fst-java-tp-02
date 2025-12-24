package exercice01;

public class LIS {
    public static int longueurLIS(int[] t) {
        int n = t.length;
        if (n == 0)
            return 0;

        int[] dp = new int[n];
        for (int i = 0; i < dp.length; i++) {
            dp[i] = 1;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (t[j] < t[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        int result = 0;
        for (int i = 0; i < n; i++) {
            result = Math.max(result, dp[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] t = { 2, 1, 4, 2, 3, 5, 1, 7 };
        System.out.println(longueurLIS(t));
    }
}
