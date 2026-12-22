package RemoveLinkedListElements;

public class Main {
    public static void main(String[] args) {

        // 1 -> 2 -> 6 -> 3 -> 4 -> 5 -> 6
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(6);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next.next = new ListNode(6);

        int val = 6;

        System.out.print("Before: ");
        printList(head);

        Solution solution = new Solution();
        head = solution.removeElements(head, val);

        System.out.print("After: ");
        printList(head);
    }

    private static void printList(ListNode head) {
        System.out.print("[");
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println("]");
    }
}
