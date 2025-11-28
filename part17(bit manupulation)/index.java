import java.util.Scanner;

public class index{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int N[] = new int[T];
        String str[] = new String[T];
        for(int i = 0; i<T; i++){
            N[i] = sc.nextInt();
            str[i] = sc.next();
        }
        
        for(int i = 0; i<T; i++){
            int count = 0;
            for(int j = 0; j<N[i]; j++){
                if(str[i].charAt(j) == 0){
                    count++;
                }else{
                    break;
                }
            }
            System.out.println(count);
        }
    }
}