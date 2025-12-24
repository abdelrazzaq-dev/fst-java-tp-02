package exercice06;

public class Kadane {

    public static int maxSubarraySum(int[] t) {
        if (t.length == 0)
            return 0;

        int currentSum = t[0];
        int maxSum = t[0];

        for (int i = 1; i < t.length; i++) {
            currentSum = Math.max(t[i], currentSum + t[i]);
            maxSum = Math.max(maxSum, currentSum);

        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] t1 = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println(maxSubarraySum(t1)); // 6

        int[] t2 = { -1, -2, -3 };
        System.out.println(maxSubarraySum(t2)); // -1

        int[] t3 = { 1, 2, 3, 4 };
        System.out.println(maxSubarraySum(t3)); // 10
    }

}
