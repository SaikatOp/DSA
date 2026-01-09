package linkedlist;

class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedList<T> {

    private Node<T> head = null;

    // add element at last
    public void add(T e) {
        Node<T> temp = new Node<>(e);
        if (head == null) {
            head = temp;
        } else {
            Node<T> curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = temp;
        }
    }

    public void addFirst(T e) {
        Node<T> temp = new Node<>(e);
        temp.next = head;
        head = temp;
    }

    public void removeFirst() {
        if (head != null) {
            head = head.next;
        }
    }

    public void removeLast() {
        if (head == null || head.next == null) {
            head = null;
            return;
        }

        Node<T> curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }
        curr.next = null;
    }

    public T getFirst() {
        if (head == null) {
            return null;
        }
        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int indexOf(T element) {
        int index = 0;
        Node<T> curr = head;

        while (curr != null) {
            if (curr.data.equals(element)) {
                return index;
            }
            curr = curr.next;
            index++;
        }
        return -1;
    }

    public void printLinkedList() {
        Node<T> curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }
}
