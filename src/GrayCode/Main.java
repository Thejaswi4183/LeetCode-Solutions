package GrayCode;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        int n = 2;

        Solution sol = new Solution();

        List<Integer> result = sol.grayCode(n);
        System.out.println(result);
    }
}
