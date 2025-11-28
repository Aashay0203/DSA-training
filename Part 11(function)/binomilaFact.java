
public class binomilaFact {
    public static int fact(int a ){
        int fact = 1;
        while(a != 1){
            fact = fact*a;
            a--;
        }
        return fact;
    } 
    public static void main(String[] args) {
        int n = 10;
        int r = 10;
        int ans = fact(n)/(fact(r)*fact(n-r));
        System.out.println("10C1 is: "+ans);
        System.out.println("hello word");
    }  
}
