package LinkedListCycleII;

public class Main {
    public static void main(String[] args) {
        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // Creating cycle: 5 -> 3
        head.next.next.next.next.next = head.next.next;

        Solution obj = new Solution();

        ListNode result = obj.detectCycle(head);

        if (result != null) {
            System.out.println("Cycle Detected!\nTail connects to node index: " + result.val);
        } else {
            System.out.println("No cycle detected!");
        }
    }
}
