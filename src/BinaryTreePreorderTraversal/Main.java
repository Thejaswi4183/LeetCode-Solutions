package BinaryTreePreorderTraversal;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        /*
                 1
                / \
               2   3
              / \
             4   5

           Preorder: Root -> Left -> Right
           Output:  [1, 2, 4, 5, 3]
        */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        Solution solution = new Solution();
        List<Integer> result = solution.preorderTraversal(root);

        System.out.println(result);
    }
}
