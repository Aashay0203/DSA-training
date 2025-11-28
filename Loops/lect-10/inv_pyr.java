public class inv_pyr {
    public static void main(String[] args) {
        int num = 4;
        for (int i = 1; i<=4; i++){
            for(int j = 1; j<=4 ; j++){
                if((i + j)<=4 ){
                    System.out.print(" ");
                }else{
                    System.out.print("*");
                }
            }System.out.println();
        }
    }
    
    
}
