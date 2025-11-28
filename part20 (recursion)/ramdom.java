public class ramdom {
    public static int uniqPath(int m, int n , int i, int j, int dat[][]){
        
        if(i >= m || j >= (n)){
            return 0;
        }
        
        if(dat[i][j] == 0){
            dat[i][j] = uniqPath(m,n,i+1,j,dat) + uniqPath(m,n,i, j+1,dat);
        }
        return dat[i][j];
        
        
    }
   public static void main(String arg[]){
    int grid[][] = {{9,1,7},{8,9,2},{3,4,6}};
    int ans[]= new int[2];
    int n = grid[0].length;
    int count[] = new int[n*n];
    //System.out.println(count.length);
        for(int i = 0; i<= n-1; i++){
            for(int j =0; j<=n-1; j++){
                count[grid[i][j]-1]++;
            }
        }
        for(int i =0; i<(n*n); i++){
            if(count[i] == 2){
                ans[0] = i+1;
            }else if(count[i] == 0){
                ans[1] = i+1;
            }
        }
        for(int i = 0; i<2; i++){
            System.out.println(ans[i]);
        }    
        
        //return ans;
    }
}
