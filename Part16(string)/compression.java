public class compression {
    public static void main(String[] args) {
        String str = "aaabbcddddee";
        StringBuilder comp = new StringBuilder("");
        int count = 0;
        for(int i = 1 ; i< str.length() ; i++){
            if(str.charAt(i) == str.charAt(i -1)){
                count++;
            }else{
                comp.append(str.charAt(i-1));
                if(count > 0){
                    comp.append(count +1);
                }
                
                count = 0;
            }
        }
        comp.append(str.charAt(str.length() - 1));
        if(count > 0){
            comp.append(count + 1);
        }
        System.out.println(comp);
    }
}
