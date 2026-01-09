package queue;

class QueueImp {
    int[] ar;
    int size;
    int capacity;
    int front;
    int rear;

    public QueueImp(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.ar = new int[capacity];
        this.front = 0;
        this.rear = -1;
    }

    void enqueue(int element) {
        if (size == capacity) {
            System.out.println("Queue is full......");
            return;
        }
        rear++;
        ar[rear] = element;
        size++;
    }
    int deQueue(){
        if(size==0){
            System.out.println("Queue is empty....");
            return -1;
        }else{
            int ele=ar[front];
            front++;
            size--;
            return ele;
        }
    }
    int getFront(){
        if(size>0){
            return ar[front];
        }else{
            System.out.println("Queue is empty....");
            return -1;
        }
    }
    int getRear(){
        if(size>0){
            return ar[rear];
        }else{
            System.out.println("Queue is empty....");
            return -1;
        }
    }
    boolean isEmpty(){
        return (rear<front);//size==0
    }
    boolean isFull(){
        return (capacity-1==rear);
    }
    int size(){
        return size;
    }
}

public class queueUsingArray  {
    public static void main(String args[]) {
        QueueImp q = new QueueImp(6);

        System.out.println(q.isEmpty());
        q.enqueue(10);
        q.enqueue(10);
        q.enqueue(10);
        q.enqueue(10);
        q.enqueue(40);
        q.enqueue(50);
//        q.enqueue(10);
        System.out.println(q.isFull());
        System.out.println(q.getFront());
        System.out.println(q.getRear());

    }
}

