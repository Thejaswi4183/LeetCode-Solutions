package FindTheDuplicateNumber;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 3, 4, 2, 2};

        Solution solution = new Solution();

        int result = solution.findDuplicate(nums);
        System.out.println(result);
    }
}

