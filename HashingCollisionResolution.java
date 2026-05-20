/*
Question:
Write a Program to illustrate the concept of Hashing
and resolve collision if there is any.
*/

public class HashingCollisionResolution {

    int size = 10;
    int table[] = new int[size];

    // Constructor
    HashingCollisionResolution() {

        for (int i = 0; i < size; i++) {
            table[i] = -1;
        }
    }

    // Hash Function
    int hashFunction(int key) {
        return key % size;
    }

    // Insert with collision handling using linear probing
    void insert(int key) {

        int index = hashFunction(key);

        // Collision handling
        while (table[index] != -1) {

            System.out.println("Collision occurred at index " + index);

            index = (index + 1) % size;
        }

        table[index] = key;
    }

    // Display hash table
    void display() {

        System.out.println("\nHash Table:");

        for (int i = 0; i < size; i++) {
            System.out.println(i + " --> " + table[i]);
        }
    }

    public static void main(String[] args) {

        HashingCollisionResolution h = new HashingCollisionResolution();

        h.insert(10);
        h.insert(20);
        h.insert(30);
        h.insert(40);
        h.insert(15);

        h.display();
    }
}
