
public class assingment {
    public static void traverse(int arr[]){
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
    public static boolean checkTwice(int arr[]){
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    return (true);
                }
            }
        }
        return false;
    }

    public static void rotation(int arr[], int k){
        for(int i = 0; i < k; i++ ){
            int temp = arr[0];
            for(int j = 0; j < arr.length -1; j++){
                arr[j] = arr[j+1];
            }
            arr[arr.length -1] = temp;
        }
    }

    public static void maxProf(int arr[]){
        int maxProf = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            for(int j = i; j >= 0; j--){
                int prof = arr[i] - arr[j];
                if(maxProf<prof){
                    maxProf = prof;
                }
            }
        }
        if(maxProf>0){
            System.out.println(maxProf);
        }else{
            System.out.println(0);
        }
    }

    public static void _3Sum(int arr[]){
    int mArr[][] = new int[arr.length][3];
        int cout = 0;
        for(int i = 0; i<arr.length-2; i++){
            for(int j = i+1; j<arr.length -1; j++ ){
                int sum = 0;
                
                for(int k = j+1; k<arr.length; k++){
                    sum = arr[i] + arr[j] + arr[k];
                    if(sum == 0){
                        mArr[cout][0] = arr[i];
                        mArr[cout][1] = arr[j];
                        mArr[cout][2] = arr[k];
                        cout++;
                        
                    }
                }
            }
        }

        for(int i = 0; i<cout; i++){
            //if(new int[]{-1, 0, 1} == new int[]{0, 1, -1}){
                
            


            for(int j = 0; j<3; j++ ){
                //for(int k = 0; k<cout)
                System.out.print(mArr[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int arr[] = {-1, 0,  1, 2, -1, -4};
        //maxProf(arr);
        //System.out.println(checkTwice(arr));
        //int k = 4;
        //rotation(arr, k);
        //traverse(arr);
        _3Sum(arr);
    }
}
