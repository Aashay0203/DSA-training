public class maxSubArr {
    
    public static void printSubArr(int arr[]){
        int preArr[]  = new int[arr.length];
        preArr[0] = arr[0];
        for(int i = 1; i<arr.length; i++){
            preArr[i] = arr[i] + preArr[i-1];     
        }
        int  maxAns = Integer.MIN_VALUE;
        for(int i = 0; i <arr.length; i++){
            int start = i;
            int ans = 0;
            for(int j = i; j<arr.length; j++){
                int end = j;
                ans = start == 0? preArr[end]: preArr[end] - preArr[start - 1];
                if(maxAns < ans){
                    maxAns = ans;
                }
            }
        }
        System.out.println("Maximum sum of Array is:" + maxAns);

    }

    public static void kadanes(int arr[]){
        int max = Integer.MIN_VALUE;
        int curr = 0;
        for(int i = 0; i < arr.length; i++){
            curr = curr + arr[i];
            if(curr < 0){
                curr = 0;
            }

            max = Math.max(curr, max);
            }
            System.out.println("Maximum Sum of Arr is:" + max);
    }

    public static void main(String[] args) {
         int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        //printSubArr(arr);
        kadanes(arr);
    }


}
