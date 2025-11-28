
import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        int sumev = 0;
        int sumodd = 0;
        while (true) { 
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
        
            if (num == 0){
                break;
            }else{
                if(num%2==0){
                sumev = sumev + num;
                }else{
                sumodd = sumodd +num;
            }
            }
       }
        System.out.println("sum of even number is " + sumev);
        System.out.println("sum of even number is " + sumodd);

    }
}
