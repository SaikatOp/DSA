package stack;

import java.util.LinkedList;

class Node{
    int data;
    Node next;

    public Node(int data){
        this.data=data;
        this.next=null;

    }
}
class Stack2<T>{
    Node top;
    LinkedList<T> myList;
    Stack2(){
        this.top=null;
        this.myList = new LinkedList<>();
    }
    public void push(int element){
        Node temp=new Node(element);
        temp.next=top;
        top = temp;

    }
    public int pop(){
        int ele=top.data;
        top=top.next;
        return ele;
    }
    public boolean isEmpty(){
        return top==null;
    }
    public int peek(){
        return top.data;
    }
}
public class StackUsingLinkedList {
    public static void main(String[] args){
        Stack2 st=new Stack2();
        System.out.println(st.isEmpty());
        st.push(10);
        System.out.println(st.peek());
        st.push(20);
        st.push(30);
        System.out.println(st.pop());

    }
}
