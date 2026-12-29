package ReverseStringII;

public class Main {
    public static void main(String[] args) {

        String s = "abcdefg";
        int k = 2;

        Solution sol = new Solution();

        String result = sol.reverseStr(s, k);
        System.out.println(result);
    }
}