public class inv_py_num {
    public static void main(String[] args) {
        int num = 4;
        for (int i = 1; i<=5; i++){
            for(int j = 1; j<=5 ; j++){
                if((i + j)<=6 ){
                    System.out.print(j);
                }else{
                    System.out.print(" ");
                }
            }System.out.println();
        }
    }
    
}
