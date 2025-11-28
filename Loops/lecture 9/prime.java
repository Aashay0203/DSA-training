
import java.util.*;

public class prime {
    public static void main(String[] args) {
        System.out.println("Enter an number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count = 0;
        for(int i = 1; i<=num; i++){
            if(num%i == 0){
                count++;
            }
        }
        if(count == 2){
           System.out.println("Entered number is an prime number "); 
        }else{
            System.out.println("Entered number is not an prime number");
        }
    }
}
