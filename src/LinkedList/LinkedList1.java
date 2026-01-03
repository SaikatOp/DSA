package LinkedList;

class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList<T> {

    Node<T> head = null;
    void add(T e) {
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

    void addFirst(T e) {
        Node<T> temp = new Node<>(e);
        temp.next = head;
        head = temp;
    }

    void printLinkedList() {
        Node<T> curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    void add(int index, T element) {
        if (index == 0) {
            addFirst(element);
            return;
        }

        Node<T> temp = new Node<>(element);
        Node<T> curr = head;
        int count = 0;

        while (count < index - 1 && curr != null) {
            curr = curr.next;
            count++;
        }

        if (curr != null) {
            temp.next = curr.next;
            curr.next = temp;
        }
    }

    void addAll(T[] elements) {
        for (T element : elements) {
            add(element);
        }
    }

    void removeFirst() {
        if (head != null) {
            head = head.next;
        }
    }

    void removeLast() {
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

    int indexOf(T element) {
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
}

// Main class
public class LinkedList1 {
    public static void main(String[] args) {

        LinkedList<Integer> l1 = new LinkedList<>();

        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);

        int result = l1.indexOf(30);
        System.out.println(result);

        l1.printLinkedList();
    }
}

