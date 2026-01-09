package queue;

import linkedlist.LinkedList;
class Queue<T> {

    private LinkedList<T> list = new LinkedList<>();

    public void enqueue(T element) {
        list.add(element);
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        T data = list.getFirst();
        list.removeFirst();
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return list.getFirst();
    }

    public boolean isEmpty() {

        return list.isEmpty();
    }
}

class QueueUsingLinkedList {

    public static void main(String[] args) {

        Queue<Integer> q = new Queue<>();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue());
        System.out.println(q.peek());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
    }
}
