/**
 * Problem: Reverse a singly linked list iteratively.
 *
 * Approach:
 * - Maintain three pointers: `prev` (initially null), `curr` (head), and `next`.
 * - Redirect `curr.next` to `prev` as we advance through the list.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class ReverseLinkedList {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
        return prev;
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

    private static String formatList(Node head) {
        if (head == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        Node curr = head;
        while (curr != null) {
            sb.append(curr.val);
            if (curr.next != null) {
                sb.append(" -> ");
            }
            curr = curr.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== Reverse Singly Linked List ===");

        Node list1 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Original: " + formatList(list1) + " -> Reversed: " + formatList(reverse(list1)));

        Node list2 = buildList(new int[]{10});
        System.out.println("Original: " + formatList(list2) + " -> Reversed: " + formatList(reverse(list2)));

        Node list3 = null;
        System.out.println("Original: " + formatList(list3) + " -> Reversed: " + formatList(reverse(list3)));
    }
}
