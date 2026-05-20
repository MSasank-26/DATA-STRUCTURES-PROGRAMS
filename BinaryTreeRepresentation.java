/*
Question:
Write a program to implement Representation of Binary tree with linked list.
*/

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BinaryTreeRepresentation {

    TreeNode root;

    public static void main(String[] args) {

        BinaryTreeRepresentation tree = new BinaryTreeRepresentation();

        // Creating Binary Tree
        tree.root = new TreeNode(10);
        tree.root.left = new TreeNode(20);
        tree.root.right = new TreeNode(30);
        tree.root.left.left = new TreeNode(40);
        tree.root.left.right = new TreeNode(50);

        System.out.println("Binary Tree Created Successfully");
    }
}
