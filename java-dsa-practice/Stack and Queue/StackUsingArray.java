/**
 * Problem: Implement a fixed-capacity Stack using an array with standard operations
 * (push, pop, peek, isEmpty, isFull, size).
 *
 * Approach:
 * - Store elements in an `int[]` array and track the top index (`top = -1` when empty).
 * - Guard against stack overflow on push and underflow on pop/peek.
 *
 * Time Complexity: O(1) for push, pop, peek, isEmpty, isFull
 * Space Complexity: O(capacity)
 */
public class StackUsingArray {

    private final int[] data;
    private int top;

    public StackUsingArray(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.data = new int[capacity];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(int value) {
        if (isFull()) {
            throw new IllegalStateException("Stack overflow: cannot push " + value);
        }
        data[++top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow: stack is empty");
        }
        return data[top--];
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return data[top];
    }

    public static void main(String[] args) {
        System.out.println("=== Stack Using Array ===");
        StackUsingArray stack = new StackUsingArray(3);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Peek after pushing 10, 20, 30: " + stack.peek());
        System.out.println("Is Full? " + stack.isFull());

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Current Size: " + stack.size() + ", Peek: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Is Empty? " + stack.isEmpty());
    }
}
