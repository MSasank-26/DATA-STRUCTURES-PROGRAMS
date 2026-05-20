/*
Question:
Write a Program to implement stack operations using arrays.
*/

public class StackUsingArray {

    int max = 5;
    int[] stack = new int[max];
    int top = -1;

    // Push operation
    void push(int value) {

        if (top == max - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        stack[++top] = value;
    }

    // Pop operation
    void pop() {

        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println("Popped Element: " + stack[top--]);
    }

    // Display stack
    void display() {

        if (top == -1) {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("Stack Elements:");

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {

        StackUsingArray s = new StackUsingArray();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        s.pop();

        s.display();
    }
}
