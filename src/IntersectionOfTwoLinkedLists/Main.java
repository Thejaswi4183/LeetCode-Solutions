package IntersectionOfTwoLinkedLists;

public class Main {
    public static void main(String[] args) {

        // Creating common intersection
        ListNode common = new ListNode(6);
        common.next = new ListNode(7);

        // List A: 1 -> 2 -> 3 -> 6 -> 7
        ListNode headA = new ListNode(1);
        headA.next = new ListNode(2);
        headA.next.next = new ListNode(3);
        headA.next.next.next = common;

        // List B: 4 -> 5 -> 6 -> 7
        ListNode headB = new ListNode(4);
        headB.next = new ListNode(5);
        headB.next.next = common;

        Solution solution = new Solution();

        ListNode intersection = solution.getIntersectionNode(headA, headB);

        if (intersection != null) {
            System.out.println("Intersection at node: " + intersection.val);
        } else {
            System.out.println("No intersection found");
        }
    }
}
