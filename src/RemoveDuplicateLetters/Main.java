package RemoveDuplicateLetters;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        String s = "cbacdcbc";

        String result = solution.removeDuplicateLetters(s);
        System.out.println(result);
    }
}
