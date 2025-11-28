public class subset {
    public static void subSets(String str, int i, String newstr){
        if(i == str.length()){
            if(newstr == ""){
                System.out.println("null");
                return;
            }else{
                System.out.println(newstr);
                return;
            }
        }

        //Recursion
        //Yes Case
        subSets(str, i+1, newstr + str.charAt(i));
        //backtracking
        subSets(str, i+1, newstr);
    }
    public static void main(String[] args) {
        String str = "abc";
        subSets(str, 0, "");
    }
}
