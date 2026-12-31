package AssignCookies;

public class Main {
    public static void main(String[] args) {

        int[] g = {1, 2, 3};
        int[] s = {1, 1};

        Solution sol = new Solution();

        int result = sol.findContentChildren(g, s);
        System.out.println(result);
    }
}
