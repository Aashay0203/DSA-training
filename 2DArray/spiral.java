public class spiral {
    public static void spiralArr(int arr[][]){
        int strow = 0;
        int enrow = arr.length -1;
        int stcol = 0;
        int encol = arr[0].length -1;

        while(strow <= enrow && stcol <= encol){
            //top
            for(int j = stcol; j<= encol; j++ ){
                System.out.print(arr[strow][j]+" ,");
            }
            //right
            for(int i = strow+1; i< enrow +1; i++ ){
                System.out.print(arr[i][encol]+" ,");
            }
            //bottom
            for(int j = encol -1; j>= stcol; j-- ){
                if(strow == enrow){
                    break;
                }
                System.out.print(arr[enrow][j]+" ,");
            }
            //left
            for(int i = enrow -1 ; i>= strow +1; i-- ){
                if(stcol == encol){
                    break;
                }
                System.out.print(arr[i][stcol]+" ,");
            }
            strow++;
            enrow--;
            stcol++;
            encol--;
        }
    }
    public static void main(String[] args) {
        int arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        spiralArr(arr);
    }
}
