/*
Question:
Get 20 numbers from user and store in array.
Create a Binary Search Tree in the sequence of input.
Perform the following:
(i) Insert an element into BST.
(ii) Delete an element from BST.
(iii) Search an element in BST.
*/

import java.util.Scanner;

class BSTNode {
    int data;
    BSTNode left, right;

    BSTNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTOperations {

    BSTNode root;

    // Insert node
    BSTNode insert(BSTNode root, int data) {

        if (root == null) {
            return new BSTNode(data);
        }

        if (data < root.data)
            root.left = insert(root.left, data);

        else if (data > root.data)
            root.right = insert(root.right, data);

        return root;
    }

    // Search node
    boolean search(BSTNode root, int key) {

        if (root == null)
            return false;

        if (root.data == key)
            return true;

        if (key < root.data)
            return search(root.left, key);

        return search(root.right, key);
    }

    // Find minimum value
    BSTNode minValue(BSTNode root) {

        while (root.left != null)
            root = root.left;

        return root;
    }

    // Delete node
    BSTNode delete(BSTNode root, int key) {

        if (root == null)
            return root;

        if (key < root.data)
            root.left = delete(root.left, key);

        else if (key > root.data)
            root.right = delete(root.right, key);

        else {

            if (root.left == null)
                return root.right;

            else if (root.right == null)
                return root.left;

            BSTNode temp = minValue(root.right);

            root.data = temp.data;

            root.right = delete(root.right, temp.data);
        }

        return root;
    }

    // Inorder Traversal
    void inorder(BSTNode root) {

        if (root != null) {

            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        BSTOperations tree = new BSTOperations();

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[20];

        System.out.println("Enter 20 numbers:");

        for (int i = 0; i < 20; i++) {

            arr[i] = sc.nextInt();
            tree.root = tree.insert(tree.root, arr[i]);
        }

        System.out.println("BST Inorder Traversal:");
        tree.inorder(tree.root);

        // Insert
        System.out.print("\nEnter element to insert: ");
        int insertValue = sc.nextInt();

        tree.root = tree.insert(tree.root, insertValue);

        System.out.println("After Insertion:");
        tree.inorder(tree.root);

        // Delete
        System.out.print("\nEnter element to delete: ");
        int deleteValue = sc.nextInt();

        tree.root = tree.delete(tree.root, deleteValue);

        System.out.println("After Deletion:");
        tree.inorder(tree.root);

        // Search
        System.out.print("\nEnter element to search: ");
        int searchValue = sc.nextInt();

        if (tree.search(tree.root, searchValue))
            System.out.println("Element Found");

        else
            System.out.println("Element Not Found");

        sc.close();
    }
}
