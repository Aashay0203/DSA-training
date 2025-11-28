public class operations {
    public static void get_ithBit(int num , int i){
        int bitmask = 1<<i;
        if((num & bitmask) == 0){
            System.out.println("Number is 0");
        }else{
            System.out.println("Number is 1");
        }
    }

    public static int  set_ith_bit(int num , int i){
        int bitmask = 1 << i;
        return(num | bitmask);
    }

    public static int clear_it_bit(int num , int i){
        int bitmask = ~(1<<i);
        return(num & bitmask);
    }

    public static void update_it_bit(int n, int i, int newBit){
        /* if(newBit == 0){
            clear_it_bit(n, i);
        }else{
            set_ith_bit(n, i);
        } */

        //Advance 
        n = clear_it_bit(n, i);
        int bitmask = newBit << i;
        System.out.println(n | bitmask);

    }

    public static int clear_last_ith_bit(int n, int i){
        int bitmask = (~0)<<i;
        return (n & bitmask);
    }

    public static int clear_range_of_bits(int n, int i, int j){
        int a = (~0) << (j+1);
        int b = (1<<i) -1;
        int bitmask = a|b;
        return( bitmask & n);
    } 

    public static boolean  power_of_two(int n){
        return ((n & (n-1)) == 0);
    } 

    public static int count_set_bits(int n){
        int count = 0;
        while(n>0){
            if((n&1) != 0){
                count ++;
            }
            n = n>>1;
        }
        return count ;
    }

    public static int fast_expo(int a, int n){
        int ans = 1;
        
        while(n>0){
            if((n&1) != 0){
                ans = ans*a;
            }
            a = a*a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String[] args) {
       /*  get_ithBit(10, 2);
        get_ithBit(10, 3); */
        //set_ith_bit(10, 2);

        //clear_it_bit(10, 1);
        boolean x = power_of_two(12);
        //System.out.println(x);

        int y = fast_expo(2,5);
        System.out.println(y);
    }

}
