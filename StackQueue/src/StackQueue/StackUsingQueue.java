//class MyStack {
//    Queue<Integer> stack;
//    public MyStack() {
//        stack = new LinkedList<>();
//    }
//
//    public void push(int x) {
//        stack.offer(x);
//    }
//
//    public int pop() {
//        Queue<Integer> temp = new LinkedList<>();
//        while(stack.size()!=1){
//            temp.offer(stack.poll());
//        }
//        int value = stack.poll();
//        stack = temp;
//        return value;
//    }
//
//    public int top() {
//        Queue<Integer> temp = new LinkedList<>();
//        while(stack.size()!=1){
//            temp.offer(stack.poll());
//        }
//        int value = stack.poll();
//        stack = temp;
//        stack.offer(value);
//        return value;
//    }
//
//    public boolean empty() {
//        return stack.isEmpty();
//    }
//}