package StackQueue;


public class QueueUsingArray {

    int[] arr=new int[5];
    private int top=0;
    private int size=0;

    void push(int n){
        if(size==5){
            System.out.println("Que is full");
            return;
        }
        arr[size]=n;
        size++;
    }

    int pop(){
        if(size==0){
            System.out.println("Queue is empty");
            return -1;
        }
        int x=arr[top];
        top++;
        size--;
        return x;
    }

    void sizze(){
        System.out.println(size);
    }

    void top(){
        System.out.println(arr[top]);
    }

    void display(){
        for (int i = top; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }



    public static void main(String[] args) {
        QueueUsingArray s=new QueueUsingArray();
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
        System.out.println("Size of the queue");
        s.sizze();
        System.out.println("top element in queue");
       s.top();

    }
}
