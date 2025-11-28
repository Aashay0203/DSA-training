public class classPrblem {
    public static int factorial(int n) {
        int fact;
        if (n == 0) {
            // System.out.println(1);
            return 1;

        } else {
            fact = n * factorial(n - 1);
            // System.out.println(fact);
            return fact;
        }
    }

    public static int sumUpToN(int n) {
        int sum;
        if (n == 0) {
            // System.out.println(1);
            return 0;

        } else {
            sum = n + sumUpToN(n - 1);
            // System.out.println(fact);
            return sum;
        }
    }

    public static int fibonacci(int n) {
        if (n == 1 || n == 0) {
            // System.out.println(n);
            return n;
        }

        int fibo = fibonacci(n - 1) + fibonacci(n - 2);
        // System.out.println(fibo);
        return fibo;
    }

    public static boolean isSorted(int arr[], int i) {
        if (i == arr.length - 1) {
            return true;
        }
        if (arr[i] < arr[i + 1]) {
            return isSorted(arr, i + 1);
        }
        return false;
    }

    public static int firstOcc(int arr[], int key, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (key == arr[i]) {
            return i;
        }
        return firstOcc(arr, key, i + 1);
    }

    public static int lastOcc(int arr[], int key, int i, int last, int count) {
        if (i == arr.length && count <= 1) {
            return -1;
        } else if (i == arr.length) {
            return last;
        }

        if (arr[i] == key) {
            last = i;
            count++;
        }

        return lastOcc(arr, key, i + 1, last, count);
    }
    public static int power(int n, int x){
        if(x==0){
            return 1;
        }
        return n*power(n, x-1);
    }

    public static int optimisedPow(int x, int n){
        if(n == 0){
            return 1;
        }

        int hlfpow = optimisedPow(x, n/2);
        int hlfPowSq = hlfpow*hlfpow;

        if(n%2 != 0){
            hlfPowSq = hlfPowSq*x;
        }
        return hlfPowSq;
    }

    public static void main(String[] args) {
         int n = 5;
        // System.out.println(fibonacci(n));
        int arr[] = { 1, 2, 3, 10, 5, 4, 6, 7, 9, 5, 67, 73, 54, 3, 2, 2 };
        // System.out.println((arr[0] < arr[1]) && (isSorted(arr, 1)));
        System.out.println(optimisedPow(2, 10));
    }
}
