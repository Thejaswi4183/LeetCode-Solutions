package RemoveKDigits;

public class Main {
    public static void main(String[] args) {
        String num = "1432219";
        int k = 3;

        Solution obj = new Solution();

        String result = obj.removeKdigits(num, k);
        System.out.println(result);
    }
}
