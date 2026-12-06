package MissingNumber;

public class Main {
    public static void main(String[] args) {
        int[] nums = {3, 0, 1};

        Solution sol = new Solution();
        int answer = sol.missingNumber(nums);

        System.out.println(answer);
    }
}
