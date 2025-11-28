
public class linerSearch {
    public static int linearSearching(int arr[], int key){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                return i;
            }
        }
         return -1;
    }

    public static int largestInarr(int arr[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length ; i++){
            if(arr[i] > max){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
            
        }
        System.out.println("Minmum number in arr is " + min);
        return max;
    }
    public static void main(String[] args) {
        int arr[] =  {1,2,3,4,5,56,67,7,8,10,5,3,53,35,64,64,644,5433,2,432,42};
        /* int ans = linearSearching(arr, 999);
        if( ans != -1){
            System.out.println("Element is found at index " + ans);
        }else{
            System.out.println("Element is not found");
        } */
        int ans1 =  largestInarr(arr);
        System.out.println("Maximum number in array is " + ans1);
    }

}
