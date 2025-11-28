public class modifiedBubbel {
    public static void traverse(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);    
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        for(int i = 0 ; i<arr.length -1; i++){
            boolean swap = false;
            for(int j =0; j< arr.length - i -1; j++){
                if(arr[j] >= arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = true;
                }
            }
            if(swap == false){
                break;
            }   
        }
        traverse(arr);
    }
}
