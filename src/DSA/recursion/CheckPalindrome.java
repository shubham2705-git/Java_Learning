package recursion;

public class CheckPalindrome {
    public static boolean checkPalindrome(String str){
        if(str.length()<=1) return true;
        if(str.charAt(0)!=str.charAt(str.length()-1)) return false;
        return checkPalindrome(str.substring(1,str.length()-1));
    }
//    public static boolean isPalin(int i, String str){
//        if(i>=str.length()/2) return true;
//        if(str.charAt(i) != str.charAt(str.length()-i-1)) return false;
//        return isPalin(i+1,str);
//    }
    public static void main(String[] args) {
        String str = "nitin";
        boolean result = checkPalindrome(str);
        System.out.println(result);
//        System.out.println(isPalin(0,str));
    }
}

