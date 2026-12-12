package IntersectionOfTwoArrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();

        for (int n : nums1) {
            set.add(n);
        }

        int[] ans = new int[Math.min(nums1.length, nums2.length)];
        int i = 0;

        for (int n : nums2) {
            if (set.remove(n)) {
                ans[i++] = n;
            }
        }

        return Arrays.copyOf(ans, i);
    }
}
