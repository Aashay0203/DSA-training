public class binToDecimal {

    public static int binToDecimal(int n){
        int ans = 0;
        int i = 0;
        while( n != 0){
            int r = n % 10;         
            ans +=  (int)Math.pow(2,i) * r;
            i++;
            n /= 10;
            
        }
        return ans;
    }

    public static int decToBin(int n){
        int pow = 0;
        int ans = 0;
        while (n != 0){
            int r = n % 2;
            ans = ans  + r *(int) Math.pow(10, pow);
            pow ++;
            n = n / 2;
        }
        return ans;
    }
    public static void main(String[] args) {
        int ans = binToDecimal(1001);
        System.out.println(ans);

        int ans1 = decToBin( 6 );
        System.out.println(ans1);
    }
}
