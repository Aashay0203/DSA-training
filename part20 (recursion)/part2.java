public class part2 {
    public static int tileingProblem(int n){
        if(n < 2 ){
            return 1;
        }
        int vert = tileingProblem(n-1);
        int hor = tileingProblem(n-2);
        return vert+hor;
    }

    public static void removingDuplicates(String str, StringBuilder newStr, int idx, boolean map[]){
        if (idx == str.length()){
            System.out.println(newStr);
            return ;
        }
        
        if(map[str.charAt(idx) - 'a'] == true){
            removingDuplicates(str, newStr, idx+1, map);
        }else{
            map[str.charAt(idx) - 'a'] =true;
            removingDuplicates(str, newStr.append(str.charAt(idx)), idx+1, map);
        }
    }

    public static int friendsParing(int n ){
        //base case
        if(n ==1 || n==2){
            return n;
        }

        int single = friendsParing(n-1);
        int dbl = (n-1) * friendsParing(n-2  );
        return (single + dbl);
    }
    public static String withoutConsicutive(String str, int i, StringBuilder newStr){
        if( i == str.length()-1){
            if(str.charAt(i) != str.charAt(i-1))
                newStr.append(str.charAt(i));
            return newStr.toString();
        }
        if(str.charAt(i) == str.charAt(i+1) && str.charAt(i) == '1'){
            newStr.append(str.charAt(i));
            return withoutConsicutive(str,i+2, newStr);
        }else{
            newStr.append(str.charAt(i));
            return withoutConsicutive(str, i+1, newStr);
        }   
    }
    public static void main(String[] args) {
        int n = 0;
        boolean map[] = new boolean[26];
        
        //System.out.println(tileingProblem(n)); 
        //removingDuplicates("appnnacollege", new StringBuilder(""), 0, map); 
        //System.out.println(friendsParing(4));
        System.out.println(withoutConsicutive("110101111",  0, new StringBuilder("")));
    }
}
