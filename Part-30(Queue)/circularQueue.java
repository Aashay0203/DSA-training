public class circularQueue {
    
    static class Queue{
        static int arr[];
        static int size;
        static int rear ;
        static int front;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public static boolean  isEmpty(){
            return (rear == -1 && front == -1);
        }

        public static boolean isFull(){
            return ((rear+1) % size == front);
        }

        //add
        public static void enqeue(int x){
            if(isFull()){
                System.out.println("Queue is full");
            }
            if(front == -1){
                front = 0;
            }
            rear = (rear+1) % size;
            arr[rear] = x;
        }

        //delete
        public static int dequeue(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
            }
            
            int result = arr[front];
            if(front == rear){
                front = rear = -1;
            }else{
                front = (front+1) % size;
            }       
            return result;
        }

        //Peak
        public static int peak(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
            }
            
            return arr[front];
        }

        
    }
    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.enqeue(1);
        q.enqeue(2);
        q.enqeue(3);
        q.enqeue(4);
        /* System.out.println(q.dequeue());
        q.enqeue(5);
        System.out.println(q.dequeue());
        q.enqeue(6); */
        while(!q.isEmpty()){
            System.out.println(q.peak());
            q.dequeue();
        }
    }
}