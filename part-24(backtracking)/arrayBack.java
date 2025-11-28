public class arrayBack {
    public static void arrayBacktracking(int arr[], int i , int val){
        if(i == arr.length){
            traverse(arr);
            return;
        }

        arr[i] = val;
        arrayBacktracking(arr, i+1, val+1);
        arr[i] -= 2; //backtracking 
    }

    public static void traverse(int arr[]){
        for(int i = 0; i< arr.length; i++){
            System.out.print(arr[i] + ",");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        arrayBacktracking(arr, 0, 1);
        traverse(arr);  
    }
}
