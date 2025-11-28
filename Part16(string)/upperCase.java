public class upperCase {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("hi i am Aayush, and how you a");
        str.setCharAt(0, (char)(str.charAt(0) - 32)); 
        for (int i = 1 ; i < str.length()-1; i++){
            if (str.charAt(i) == ' ' && str.charAt(i+1)>='a' && str.charAt(i+1) <='z' ){
                str.setCharAt(i+1, (char)(str.charAt(i +1) -32));
            }
        }
        System.out.println(str);
    }
}
