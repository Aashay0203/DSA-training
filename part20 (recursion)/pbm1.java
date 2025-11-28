public class pbm1 {
    public static int printNum(int n ){
        if(n == 1){
            System.out.println(1);
            return 0;
        }else{
            System.out.println(n);
            return printNum(n-1);
        }
    }
    public static void printInc(int n ){
        if(n == 1){
            System.out.println(1);
            return ;
        }
            
        printInc(n-1);
        System.out.println(n);
        
    }
    
    public static void main(String[] args) {
        int n = 10;
        printInc(n);
    }
}
