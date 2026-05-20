/*
Question:
WAP to implement basic hashing techniques.
*/

public class BasicHashingTechniques {

    int size = 10;
    int hashTable[] = new int[size];

    // Constructor
    BasicHashingTechniques() {

        for (int i = 0; i < size; i++) {
            hashTable[i] = -1;
        }
    }

    // Hash Function
    int hashFunction(int key) {
        return key % size;
    }

    // Insert using linear probing
    void insert(int key) {

        int index = hashFunction(key);

        while (hashTable[index] != -1) {
            index = (index + 1) % size;
        }

        hashTable[index] = key;
    }

    // Display hash table
    void display() {

        System.out.println("Hash Table:");

        for (int i = 0; i < size; i++) {
            System.out.println(i + " --> " + hashTable[i]);
        }
    }

    public static void main(String[] args) {

        BasicHashingTechniques h = new BasicHashingTechniques();

        h.insert(10);
        h.insert(20);
        h.insert(30);
        h.insert(25);

        h.display();
    }
}
