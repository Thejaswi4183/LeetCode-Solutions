package NextPermutation;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] nums = {1, 2, 3};
        sol.nextPermutation(nums);

        System.out.println(Arrays.toString(nums));
    }
}
