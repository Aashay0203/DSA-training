public class Solution {
    public static int uniqPath(int m, int n , int i, int j, int dat[][]){
        
        if(i >= m || j >= (n)){
            return 0;
        }
        
        if(dat[i][j] == 0){
            dat[i][j] = uniqPath(m,n,i+1,j,dat) + uniqPath(m,n,i, j+1,dat);
        }
        return dat[i][j];
        
        
    }
    public static void main(String[] args) {
        int m = 3;
        int n = 7;
        int dat[][] =  new int[m][n];
        for(int a = 0; a<m; a++ ){
            for(int b= 0; b<n; b++){
                dat[a][b] = 0;
            }
        }
        //return uniqPath(m,n,0,0,dat);
        System.out.println(uniqPath(m,n,0,0,dat));
    }
}