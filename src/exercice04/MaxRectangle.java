package exercice04;

import java.util.Stack;

public class MaxRectangle {

    public static int maxRectangle(int[][] m) {
        if (m.length == 0 || m[0].length == 0) {
            return 0;
        }

        // Build heights
        int[][] h = new int[m.length][m[0].length];
        for (int j = 0; j < m[0].length; j++) {
            h[0][j] = m[0][j];
        }
        for (int i = 1; i < h.length; i++) {
            for (int j = 0; j < h[i].length; j++) {
                if (m[i][j] == 1) {
                    h[i][j] = h[i - 1][j] + 1;
                } else {
                    h[i][j] = 0;
                }
            }
        }

        // Find max area across all rows
        int maxArea = 0;
        for (int i = 0; i < h.length; i++) {
            int area = largestRectangleInHistogram(h[i]);
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    public static int largestRectangleInHistogram(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;

        for (int j = 0; j < heights.length; j++) {
            while (!stack.isEmpty() && heights[j] < heights[stack.peek()]) {
                int poppedIdx = stack.pop();
                int height = heights[poppedIdx];

                int width;
                if (stack.isEmpty()) {
                    width = j;
                } else {
                    width = j - stack.peek() - 1;
                }

                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(j);
        }

        while (!stack.isEmpty()) {
            int poppedIdx = stack.pop();
            int height = heights[poppedIdx];

            int width;
            if (stack.isEmpty()) {
                width = heights.length;
            } else {
                width = heights.length - stack.peek() - 1;
            }

            maxArea = Math.max(maxArea, height * width);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[][] m = {
                { 0, 1, 1, 0, 1 },
                { 1, 1, 1, 1, 0 },
                { 1, 1, 1, 1, 0 },
                { 1, 1, 0, 0, 1 }
        };

        System.out.println("Max rectangle area: " + maxRectangle(m)); // Should print 8
    }
}
