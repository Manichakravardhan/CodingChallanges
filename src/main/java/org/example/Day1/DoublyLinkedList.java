package org.example.Day1;


class Node<T> {
    Node<T> prev;
    Node<T> next;
    T val;

    public Node(Node<T> prev, Node<T> next, T val) {
        this.prev = prev;
        this.next = next;
        this.val = val;
    }
}


public class DoublyLinkedList<T> {

    Node<T> head;

    void add(T data) {
        if(head.next == null) {
            Node<T> new_node = new Node<T>(head, null, data);
        } else {

        }
    }
    void addAtPosition(T data, int position) {}
    void remove(T key) {}

}
