public class assingment {
    public static int countVowel(String str){
        int count = 0;
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) >= 'a' && str.charAt(i) <= 'z'){
                count ++;
            }
        }
        return count;
    }

    public static boolean checkAnagrams(String str1, String str2){
        char count = 0;
        for (int i = 0; i < str1.length(); i++) {
            for (int j = 0; j < str2.length(); j++) {
                if(str1.charAt(i ) == str2.charAt(j)){
                    count++;
                }
            }
            
        }
        if( count == str1.length()){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        /* String str = "AaShaay";
        System.out.println("Number of vowels are " + countVowel(str)); */
        /* String str="ShradhaDidi";
        String str1="ApnaCollege";
        String str2="ShradhaDidi";
        System.out.println(str.equals(str1) +" "+str.equals(str2)); */
        /* String str="ApnaCollege".replace("l","");
        System.out.println(str); */

        String str1 = "race";
        String str2 = "care";
        System.out.println(checkAnagrams(str1, str2));

    }
}
