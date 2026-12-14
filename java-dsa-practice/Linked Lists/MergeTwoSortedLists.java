/**
 * Problem: Merge two sorted singly linked lists into a single sorted linked list.
 *
 * Approach:
 * - Use a dummy head node and a `tail` pointer.
 * - Compare current nodes of both lists and attach the smaller one to `tail`.
 * - Attach any remaining nodes once one list is exhausted.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(1) auxiliary space
 */
public class MergeTwoSortedLists {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node mergeSorted(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }

        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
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
        System.out.println("=== Merge Two Sorted Linked Lists ===");

        Node l1 = buildList(new int[]{1, 2, 4});
        Node l2 = buildList(new int[]{1, 3, 4, 6});
        System.out.println("List1: " + formatList(l1) + ", List2: " + formatList(l2));
        System.out.println("Merged: " + formatList(mergeSorted(l1, l2)));

        Node empty = null;
        Node nonEmpty = buildList(new int[]{0, 5});
        System.out.println("Merged with empty list: " + formatList(mergeSorted(empty, nonEmpty)));
    }
}
