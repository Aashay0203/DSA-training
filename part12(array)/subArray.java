public class subArray {
    public static void printSubArr(int arr[]){
        int minAns = Integer.MAX_VALUE, maxAns = Integer.MIN_VALUE;
        for(int i = 0; i <arr.length; i++){
            for(int j = i+1; j<=arr.length; j++){
                int ans = 0;
                for(int k = i; k < j; k++){
                    ans = ans + arr[k];
                    System.out.print(arr[k]);
                }
                if(maxAns < ans){
                    maxAns = ans;
                }if(minAns > ans){
                    minAns = ans;
                }
                System.out.println(" Sum of Arry is:" + ans);
                
            }System.out.println();
        }
        System.out.println("Maximum sum of Array is:" + maxAns);
        System.out.println("Minimum  sum of Array is:" + minAns);

    }

    public static void main(String[] args) {
         int arr[] = {1,2,3,4,5};
        printSubArr(arr);
    }
}
