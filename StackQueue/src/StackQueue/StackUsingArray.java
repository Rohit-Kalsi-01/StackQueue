package StackQueue;

public class StackUsingArray {

    int[] arr=new int[5];
    private int top=0;
    private int size=0;

    void push(int n){
       if(top==5){
           System.out.println("Stack overflow");
           return;
       }
       arr[top]=n;
       top++;
       size++;
    }
     int pop(){
        if(top==0){
            System.out.println("Stack is empty");
            return -1;
        }
        int x=arr[top-1];
        top--;
        size--;
        return x;
    }
    void sizze(){
        System.out.println(size);
    }
    int peak(){
        return arr[top-1];
    }
    void display(){
        for (int i = 0; i <top ; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
     StackUsingArray s=new StackUsingArray();
     s.push(2);
     s.push(3);
     s.push(4);
     s.push(33);
     s.push(44);
        System.out.println("before");
     s.display();
     s.pop();
     s.pop();
        System.out.println("after");
     s.display();
        System.out.println("Size of the stack");
     s.sizze();
        System.out.println("top element in stack");
     int c=s.peak();
        System.out.println(c);
    }
}
