package stack;

import java.util.ArrayList;

class Stack {
    ArrayList<Integer> al;
    int top;

    Stack() {
        al = new ArrayList<>();
        top = -1;
    }

    void push(int element) {
        al.add(element);
        top++;
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        int value = al.get(top);
        al.remove(top);
        top--;
        return value;
    }
}

public class StackUsingArrayList {
    public static void main(String[] args) {
        Stack st = new Stack();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.pop());
        System.out.println(st.pop());
    }
}
