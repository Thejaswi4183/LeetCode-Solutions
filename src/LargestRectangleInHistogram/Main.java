package LargestRectangleInHistogram;

public class Main {
    public static void main(String[] args) {
        int[] heights = {2, 1, 5, 6, 2, 3};

        Solution solution = new Solution();
        int result = solution.largestRectangleArea(heights);

        System.out.println(result);
    }
}
