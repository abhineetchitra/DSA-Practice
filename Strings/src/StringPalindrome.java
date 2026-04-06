public class StringPalindrome {
    public static void main(String[] args) {
        String str="racecar";
        System.out.println(palindoom(str));
    }
    public static boolean palindoom(String s){
        for(int i=0; i<s.length()/2; i++){
            if(s.charAt(i)!=s.charAt(s.length()-i-1)){
                return false;
            }
        }
        return true;
    }
}
