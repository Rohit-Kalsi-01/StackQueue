//class MyQueue {
//    Stack<Integer> queue;
//
//    public MyQueue() {
//        queue = new Stack<>();
//    }
//
//    public void push(int x) {
//        queue.add(x);
//    }
//
//    public int pop() {
//        Stack<Integer> temp = new Stack<>();
//        while(queue.size()!=1){
//            temp.add(queue.pop());
//        }
//        int value = queue.pop();
//        while(!temp.isEmpty()){
//            queue.add(temp.pop());
//        }
//        return value;
//    }
//
//    public int peek() {
//        Stack<Integer> temp = new Stack<>();
//        while(queue.size()!=1){
//            temp.add(queue.pop());
//        }
//        int value = queue.pop();
//        queue.add(value);
//        while(!temp.isEmpty()){
//            queue.add(temp.pop());
//        }
//        return value;
//    }
//
//    public boolean empty() {
//        return queue.isEmpty();
//    }
//}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */