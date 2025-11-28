
import java.util.Scanner;

public class numCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Enter an number");
            int n = sc.nextInt();
            if (n % 10 == 0) {
                System.out.println("You enter the multiple of 10");
                break;
            }
        }
        sc.close();
    }
}
