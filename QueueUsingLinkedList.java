/*
Question:
Write a Program to implement queue operations using linked list.
*/

class QNode {
    int data;
    QNode next;

    QNode(int data) {
        this.data = data;
        next = null;
    }
}

public class QueueUsingLinkedList {

    QNode front, rear;

    // Enqueue operation
    void enqueue(int data) {

        QNode newNode = new QNode(data);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    // Dequeue operation
    void dequeue() {

        if (front == null) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Dequeued Element: " + front.data);

        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Display queue
    void display() {

        QNode temp = front;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        QueueUsingLinkedList q = new QueueUsingLinkedList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();
    }
}
