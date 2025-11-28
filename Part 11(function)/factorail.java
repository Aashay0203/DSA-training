
import java.util.Scanner;


public class factorail {
    public static int factorial(int num){
        int ans = 1;
        while (num != 1){
            ans = ans*num;
            num--;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int ans = factorial(num);
        System.out.println(ans);
        
    }
}
