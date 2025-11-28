

public class assingment {
    public static void sevenSrearch(int arr[][], int key) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[0].length; j++){
                if(arr[i][j] == key){
                    count ++; 
                }
            }
            
        }
        System.out.println("Number of time " + key + " occurs is:" + count);

    }

    public static void sumArr(int arr[][], int row){
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            sum = sum + arr[row-1][i];
        }
        System.out.println("sum of array of row number " + row + " is:" + sum );
    }

    public static void transverse(int arr[][]){
        int arr1[][] = new int[arr[0].length][arr.length];
        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j < arr[0].length ; j++){
                arr1[j][i] = arr[i][j];
            }
        }
        for(int i = 0; i<arr1.length; i++){
            for(int j = 0; j < arr1[0].length ; j++){
                System.out.print(arr1[i][j] + " " ); 
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int arr[][] = { {1,4,9},{11,4,3}};
        //int key = 7;
        //sevenSrearch(arr, key);
        //sumArr(arr, 2);
        transverse(arr);

    }
}
 