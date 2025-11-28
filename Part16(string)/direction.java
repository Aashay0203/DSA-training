public class direction{
    public static void main(String[] args) {
        String str = "WNEENESENNN";
        int x = 0;
        int y = 0;
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == 'W'){
                x--;
            }else if(str.charAt(i) == 'E'){
                x++;
            }else if(str.charAt(i) == 'N'){
                y++;
            }else if(str.charAt(i) == 'S'){
                y--;
            }else{
                System.out.println("You Enter a Invalid Character in a String");
            }
        }
        double dist = Math.sqrt(Math.pow(x,2) + Math.pow(y, 2));
        System.out.println("Final distance is " + dist);
    }
}