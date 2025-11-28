public class searchStArr {
    public static void searchStArrr(int arr[][], int key){
        for(int i = 0; i< arr[0].length ; i++){
            
            if(arr[i][i] <= key){
                i++;
            }
            
            if(arr[i][i] == key){
                System.out.print("Index are" + "(" + i +","+ i +")" );
            }else if (arr[i][i] > key){
                for(int j = i; j >= 0; j--){
                    //checking in row
                    //System.out.print(arr[i][j] +",");

                    //checking a column
                    //System.out.print(arr[j][i] + ",");
                    if(arr[i][j] == key){
                        System.out.println("Index are" + "(" + i+","+j+")");
                    }else if(arr[j][i] == key){
                        System.out.println("Index are" + "(" + j+","+i+")");
                    }
                    
                }
                break;
            }
        }
    }
    public static boolean classSearch(int arr[][], int key){
        int col = arr[0].length -1;
        int row = 0;
        while(col >= 0 && row < arr.length ){
            if(key == arr[row][col] ){
                System.out.println("Index of Element is : (" + row + "," + col + ")");
                return true;
            }else if(key < arr[row][col]){
                col--;
            }else{
                row++;
            }
        }
        System.out.println("Number is not found");
        return false;
    }
    public static void main(String[] args) {
        int arr[][] = {{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        //searchStArrr(arr, 48);
        classSearch(arr, 48);
    }
}
