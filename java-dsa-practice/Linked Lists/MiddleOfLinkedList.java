/**
 * Problem: Find the middle node of a singly linked list.
 * For an even number of nodes, return the second middle node.
 *
 * Approach:
 * - Use slow and fast pointers (Floyd's tortoise and hare).
 * - Move `slow` by 1 step and `fast` by 2 steps; when `fast` reaches the end,
 *   `slow` points to the middle node.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class MiddleOfLinkedList {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node findMiddle(Node head) {
        if (head == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private static Node buildList(int[] values) {
        Node dummy = new Node(0);
        Node tail = dummy;
        for (int v : values) {
            tail.next = new Node(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println("=== Middle of Linked List ===");

        Node oddList = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("List [1, 2, 3, 4, 5] -> Middle: " + findMiddle(oddList).val);

        Node evenList = buildList(new int[]{1, 2, 3, 4, 5, 6});
        System.out.println("List [1, 2, 3, 4, 5, 6] -> Middle: " + findMiddle(evenList).val);

        Node single = buildList(new int[]{42});
        System.out.println("List [42] -> Middle: " + findMiddle(single).val);

        System.out.println("Empty List -> Middle: " + findMiddle(null));
    }
}
