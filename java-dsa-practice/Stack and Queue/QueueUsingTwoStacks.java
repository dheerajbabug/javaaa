import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Implement a FIFO Queue using two LIFO Stacks.
 *
 * Approach:
 * - Maintain `inStack` for incoming elements (enqueue) and `outStack` for outgoing elements.
 * - On dequeue/peek, transfer elements from `inStack` to `outStack` only when `outStack` is empty.
 * - Each element moves from `inStack` to `outStack` at most once.
 *
 * Time Complexity:
 * - enqueue: O(1)
 * - dequeue / peek: Amortized O(1), worst-case O(n)
 * Space Complexity: O(n)
 */
public class QueueUsingTwoStacks {

    private final Deque<Integer> inStack = new ArrayDeque<>();
    private final Deque<Integer> outStack = new ArrayDeque<>();

    public void enqueue(int value) {
        inStack.push(value);
    }

    public int dequeue() {
        shiftStacksIfNeeded();
        if (outStack.isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }
        return outStack.pop();
    }

    public int peek() {
        shiftStacksIfNeeded();
        if (outStack.isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }
        return outStack.peek();
    }

    public boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    private void shiftStacksIfNeeded() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Queue Using Two Stacks ===");
        QueueUsingTwoStacks queue = new QueueUsingTwoStacks();

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("Front (peek): " + queue.peek());
        System.out.println("Dequeued: " + queue.dequeue());
        queue.enqueue(4);
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Is Empty? " + queue.isEmpty());
    }
}
