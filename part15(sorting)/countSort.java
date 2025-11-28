public class countSort {
    public static void traverse(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,4,1,3,2,4,3,7,377};
        int max = 377;
        int cout[] = new int[max+1];

        //making al element of cout zero
        for(int i = 0; i<max +1  ; i++){
            cout[i] =0;
        }

        //freq count 
        for(int i = 0; i<arr.length ; i++){       
                cout[arr[i]]++;    
        }

        //printing cout array
        //traverse(cout);
        int j=0;
        for(int i = 0; i < arr.length; i++){
            while(cout[i] != 0){
                arr[j] = i;
                cout[i]--;
                j++;
            }
        }
        traverse(arr);
    }
}
