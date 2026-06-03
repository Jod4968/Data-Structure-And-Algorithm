package String;

public class Palindrome {
    public static void main(String[] args) {
         String word = "oo";
          System.out.println(isPal(word));
    }
    static boolean isPal(String word){
    int start = 0;
    int end = word.length()-1;
    while(start<=end){
       if(word.charAt(start)!=word.charAt(end)){
        return false;
       }
       start++;
       end--;
    }
    return true;}
}
