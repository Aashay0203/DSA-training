public class palindrome {
    public static void checkPalindrome(int n){
        int num = n;
        
        int rev = 0;
        while(n != 0){
            int r = n % 10;
            rev = rev * 10 + r;
            n = n/10;
        }
        if(num == rev){
            System.out.println("Number is a Pallindrome");
        }else{
            System.out.println("Number is not  a Pallindrome");
        }       
    }

    public static void sumOfNum(int n){
        int sum = 0;
        while(n != 0){
            int r = n % 10;
            sum = sum + r;
            n = n/10;
        }
        System.out.println("sum of digit is : " + sum);      
    }
    public static void main(String[] args) {
        int num = 12345;
        sumOfNum(num);

    }
}
