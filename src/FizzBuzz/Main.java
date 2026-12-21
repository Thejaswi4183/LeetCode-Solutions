package FizzBuzz;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Solution obj = new Solution();

        int n = 15;
        List<String> result = obj.fizzBuzz(n);

        System.out.println(result);
    }
}
