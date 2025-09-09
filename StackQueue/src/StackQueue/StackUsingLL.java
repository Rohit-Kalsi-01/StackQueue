package StackQueue;

public class StackUsingLL {
    public  static class Node{
        int val;
        Node next;
        public  Node(int val){
            this.val=val;
            this.next=next;
        }
    }
    public static class Sttack{
        private int size=0;
        private Node head=null;

        void push(int n){
            Node temp=new Node(n);
            temp.next=head;
            head=temp;
            size++;
        }

        int pop(){
            if(head==null){
                System.out.println("Stack overflow");
                return -1;
            }
            int x=head.val;
            head=head.next;
            size--;
            return x;
        }

        void top(){
            System.out.println(head.val);
        }

        void sizee(){
            System.out.println(size);
        }

        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }

    }
    public static void main(String[] args) {
      Sttack s=new Sttack();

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
        s.sizee();
        System.out.println("top element in stack");
        s.top();

    }
}
