public class oddEven {
    public static void oddEvenCheck(int num){
        int bitmask = 1;
        if((num & bitmask)  == 0){
            System.out.println("Even Number");
        }else{
            System.out.println("Number is odd");
        }
    }
    public static void main(String[] args) {
        oddEvenCheck(3);
        oddEvenCheck(4);
    }
}
