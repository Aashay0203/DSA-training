public class insertionSort {
    public static void traverse(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);    
        }
    }
    public static void myInsertionSort(int arr[]){
        for(int i = 1 ; i < arr.length ; i++){
            int temp = arr[i];
            int cout = 0;
            for(int j = i - 1; j>=0; j--){
                if(temp < arr[j]){
                    arr[j+1] = arr[j];
                    cout++;
                }
            }
            arr[i-cout] = temp;
        }
    }
    public static void classInsertionSort(int arr[]){
        for(int i = 1 ; i < arr.length ; i++){
            int curr = arr[i];
            int prev = i - 1;
            while(prev >= 0 && arr[prev] > curr){
                arr[prev + 1] = arr[prev];
                prev--;
            }
            
            arr[ prev +1] = curr;
        }
    }

    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        //myInsertionSort(arr);
        classInsertionSort(arr);
        traverse(arr);
        
    }
    
}
