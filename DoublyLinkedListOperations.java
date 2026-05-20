/*
Question:
Write a Program to implement doubly linked list and its operations.
*/

class DNode {
    int data;
    DNode prev, next;

    DNode(int data) {
        this.data = data;
        prev = next = null;
    }
}

public class DoublyLinkedListOperations {

    DNode head;

    // Insert at end
    void insert(int data) {

        DNode newNode = new DNode(data);

        if (head == null) {
            head = newNode;
            return;
        }

        DNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    // Display forward
    void displayForward() {

        DNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        DoublyLinkedListOperations list = new DoublyLinkedListOperations();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        System.out.println("Doubly Linked List:");
        list.displayForward();
    }
}
