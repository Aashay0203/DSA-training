public class arrRev {
    public static void reverseArr(int arr[]){
        int i = 0;
        int j = arr.length - 1;
        while(i<j){
            int temp =  arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,3,4,56,7,8,9,10,12,13,14};
        reverseArr(arr1);
        for(int i = 0; i<arr1.length; i++){
            System.out.println(arr1[i]);
        }
    }


}
