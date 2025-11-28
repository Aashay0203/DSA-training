public class butterflly{
    public static void main(String[] args) {
        int n = 4;
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=(2*n - i); j++){
                
                if(i>=j){
                    System.out.print("*");
                }else{
                    System.out.print("/");
                }
            }for(int j = (2*n - i); j<=(2*n - i); j++){
                //System.out.println("*");
            }

            
            System.out.println();
            
        }
    }
}