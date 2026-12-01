package PalindromeLinkedList;

public class Main {
    public static void main(String[] args) {

        // 1 -> 2 -> 2 -> 1
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);

        Solution solution = new Solution();

        boolean result = solution.isPalindrome(head);
        System.out.println(result);
    }
}
