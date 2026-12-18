package NumberOfBoomerangs;

public class Main {
    public static void main(String[] args) {
        int[][] points = {
                {0, 0},
                {1, 0},
                {2, 0}
        };

        Solution sol = new Solution();
        int result = sol.numberOfBoomerangs(points);

        System.out.println(result);
    }
}
