// Q1. Create a Doubly Linked List and Print It in Both Directions
// Write a Java program that takes N integers as input and builds a doubly linked list from them, inserting each value
// at the end so the nodes stay in the same order as the input. For every new node, set its prev reference to the
// current last node and the next reference of the current last node to the new node. Then print the list from head to
// tail using the next references, and from tail to head using the prev references.
// Input Format: The first line contains an integer N, representing the number of nodes. The second line contains N
// integers representing the node values from head to tail.
// Output Format: Print the node values from head to tail on the first line, and from tail to head on the second line,
// separated by a space.

import java.util.Scanner;

public class L1 {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create the doubly linked list
        for (int i = 0; i < n; i++) {

            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Print from head to tail
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        // Print from tail to head
        temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        sc.close();
    }
}