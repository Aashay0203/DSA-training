public class classWork {
    static class Queue{
        static int arr[];
        static int size;
        static int rear ;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
        }

        public static boolean  isEmpty(){
            return (rear == -1);
        }

        //add
        public static void enqeue(int x){
            if(rear == size-1){
                System.out.println("Queue is full");
            }
            rear = rear+1;
            arr[rear] = x;
        }

        //delete
        public static int dequeue(){
            if(rear == -1){
                System.out.println("Queue is Empty");
            }

            int front = arr[rear];
            for(int i = 0; i<size -1; i++){
                arr[i] = arr[i+1];
            }
            rear = rear -1;
            return front;
        }

        //Peak
        public static int peak(){
            if(rear == -1){
                System.out.println("Queue is Empty");
            }
            
            return arr[0];
        }

        
    }
    public static void main(String[] args) {
        Queue queue = new Queue(4);
        queue.enqeue(1);
        queue.enqeue(2);
        queue.enqeue(3);
        queue.enqeue(4);
        while(!queue.isEmpty()){
            System.out.println(queue.peak());
            queue.dequeue();
        }
    }
}
