/**
 * Problem: Detect if a singly linked list contains a cycle (loop).
 *
 * Approach:
 * - Use Floyd's Cycle Detection Algorithm (slow moves 1 step, fast moves 2 steps).
 * - If a cycle exists, `slow` and `fast` will eventually meet inside the cycle.
 * - If `fast` reaches null, there is no cycle.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class DetectCycleInLinkedList {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static boolean hasCycle(Node head) {
        if (head == null || head.next == null) {
            return false;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("=== Detect Cycle in Linked List ===");

        // List with cycle: 3 -> 2 -> 0 -> -4 -> (back to 2)
        Node n1 = new Node(3);
        Node n2 = new Node(2);
        Node n3 = new Node(0);
        Node n4 = new Node(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;
        System.out.println("Cyclic List -> hasCycle: " + hasCycle(n1));

        // Acyclic list: 1 -> 2 -> 3
        Node a1 = new Node(1);
        a1.next = new Node(2);
        a1.next.next = new Node(3);
        System.out.println("Acyclic List -> hasCycle: " + hasCycle(a1));

        // Empty list
        System.out.println("Empty List -> hasCycle: " + hasCycle(null));
    }
}
