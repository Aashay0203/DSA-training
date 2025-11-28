public class selectionSort {
    
    public static void traverse(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);    
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        for(int i = 0 ; i < arr.length - 1; i++){
            int sm = i;
            for(int j = i + 1 ; j < arr.length  ; j++){
                if(arr[sm] > arr[j]){
                    sm = j;
                }
            }
            //swap
            int temp = arr[sm];
            arr[sm] = arr[i];
            arr[i] = temp;
            
        }
        traverse(arr);
        
    }
}

    
