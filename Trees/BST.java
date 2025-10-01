package Trees;

import java.util.*;

public class BST {

    // Node class representing each node in the BST
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    // Constructor
    public BST() {
        root = null;
    }

    // Time Complexity: O(h), h = height of tree
    // Space Complexity: O(h) due to recursion
    public Node insert(Node root, int key) {
        if (root == null) {
            return new Node(key);
        }

        if (key < root.data) {
            root.left = insert(root.left, key);
        } else if (key > root.data) {
            root.right = insert(root.right, key);
        }
        // Duplicate keys are ignored
        return root;
    }

    // Wrapper for insertion
    public void insert(int key) {
        root = insert(root, key);
    }

    // Inorder traversal: Left -> Root -> Right
    public void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Wrapper for inorder traversal
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    public static void main(String[] args) {
        BST tree = new BST();

        // Insert nodes
        int[] keys = {50, 30, 20, 40, 70, 60, 80};
        for (int key : keys) {
            tree.insert(key);
        }

        // Display inorder traversal
        System.out.print("Inorder traversal of BST: ");
        tree.inorder();  // Output: 20 30 40 50 60 70 80
    }
}

