package stack;

class Stack1 {
    int[] arr;
    int top;
    int size;

    Stack1(int size) {
        this.size = size;
        arr = new int[size];
        top = -1;
    }

    void push(int element) {
        if (top == size - 1) {
            System.out.println("Stack is Full");
            return;
        }
        top++;
        arr[top] = element;
        System.out.println(element + " pushed");
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int removed = arr[top];
        top--;
        return removed;
    }

    int peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return arr[top];
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class StackUsingArray {
    public static void main(String[] args) {
        Stack1 st = new Stack1(5);

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println("Top element: " + st.peek());
        System.out.println("Popped: " + st.pop());

        System.out.println("Stack elements:");
        st.display();
    }
}

