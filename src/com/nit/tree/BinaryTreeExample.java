package com.nit.tree;

class Node {
    int value;
    Node left;
    Node right;

    Node(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Node{" + "value=" + value + ", left=" + left + ", right=" + right + '}';
    }
}

public class BinaryTreeExample {

    public static void main(String[] args) {

        final Node root = insert(null, 10);
        insert(root, 3);
        insert(root, 8);
        insert(root, 2);
        insert(root, 4);
        insert(root, 20);
        insert(root, 15);

        System.out.println("-----in order-----");
        inorder(root);
        System.out.println("-----pre order-----");
        preorder(root);
        System.out.println("-----post order-----");
        postorder(root);

    }

    public static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }
        if (value < root.value) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }
        return root;
    }


    public static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.value);
            inorder(root.right);
        }
    }


    public static void preorder(Node root) {
        if (root != null) {
            System.out.println(root.value);
            preorder(root.left);
            preorder(root.right);
        }
    }

    public static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.value);

        }
    }

}


