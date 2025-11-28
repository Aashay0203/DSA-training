public class queue_LL {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    static class Queue{
        static Node head = null;
        static Node tail = null;

        //Is Empty
        static boolean isEmpty(){
            return( head == null && tail == null);
        }

        //Adding Node 
        static void addNode(int data){
            Node newNode = new Node(data);
            if(isEmpty()){
                head = tail = newNode;
                return;
            }
            tail.next = newNode;              
            
            tail = newNode;           
        }

        //deleting node 
        static int deleteNode(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            int result = head.data; 

            
            if(head == tail){
                head = tail = null;
            }else{
                head = head.next;
            }
            
            return result;
        }

        //Peak
        static int peek(){
           if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data; 
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.addNode(1);
        q.addNode(2);
        q.addNode(3);
        q.addNode(4);
       
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.deleteNode();
        }
    }
}
