public class diagSum {
    public static int mydiagSumm(int arr[][]){
        int n = arr.length -1;
        int x = 0; 
        int y = n; // 3
        int sum1 =0;
        int sum2 = 0;
        
        for(int i = 0; i <= n; i++){
            for(int j = 0; j<= n; j++){
                if(i == j){
                    sum1 += arr[i][j];
                }
                if(x == i && y == j){
                    sum2 += arr[i][j];
                    x++;
                    y--;
                }
            }
        }

        if(n%2 == 0){
            sum2 = sum2 - arr[(n-1)/2][(n-1)/2];
        }

        return (sum1 + sum2 );
    }

    public static int diagSumm(int arr[][]){
        int n = arr.length;
        int sum = 0;
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j<n; j++){
                if(i == j){
                    sum += arr[i][j];
                }else if((i + j ) == n-1){
                    sum += arr[i][j];  
                }
            }
        }

        return (sum);
    }

    public static int opdiagSumm(int arr[][]){
        int n = arr.length;
        int sum = 0;
        
        for(int i = 0; i < n; i++){
            //1st daig
            sum += arr[i][i];

            //2nd diag

            sum += arr[i][n-1-i] ; // j + 1- = n   so j = n+1-i
        }

        return (sum);
    }
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(opdiagSumm(arr));
    }
}
