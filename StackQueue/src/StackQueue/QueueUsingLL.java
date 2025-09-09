package StackQueue;

public class QueueUsingLL {
    public  static class Node{
        int val;
        StackUsingLL.Node next;
        public  Node(int val, StackUsingLL.Node next){
            this.val=val;
            this.next=next;
        }
    }
    public static class que{
        int size=0;
        int top=0;
        StackUsingLL.Node head=null;


        void push(int n){
            StackUsingLL.Node temp=new StackUsingLL.Node(n);
            temp.next=head;
            head=temp;
            size++;
        }

        int pop(){
            if (head == null) {
                System.out.println("Queue Underflow");
                return -1;
            }

            StackUsingLL.Node temp = head;
            StackUsingLL.Node prev = null;

            // Traverse to last node (FIFO pop)
            while (temp.next != null) {
                prev = temp;
                temp = temp.next;
            }

            int val = temp.val;

            if (prev == null) {
                // Only one element
                head = null;
            } else {
                prev.next = null;
            }

            size--;
            return val;
        }

        void top(){
            System.out.println(head.val);
        }

        void sizee(){
            System.out.println(size);
        }

        void  display(){
            StackUsingLL.Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }

    }
    public static void main(String[] args) {
       que s=new que();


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
