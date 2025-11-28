import java.util.Stack;

public class stack_queue {
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        //Is Empty
        public  static boolean  isEmpty(){
            return s1.isEmpty();
        }

        //Add 
        public static void add(int data){

            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }

            s1.push(data);

            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

        //remove 
        public static int remove(){
            if(s1.isEmpty()){
                System.out.println("Stack is Empty");
                return -1;
            }
            int res = s1.pop();
            return res;
        }

        //remove 
        public static int peek(){
            if(s1.isEmpty()){
                System.out.println("Stack is Empty");
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
       
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
