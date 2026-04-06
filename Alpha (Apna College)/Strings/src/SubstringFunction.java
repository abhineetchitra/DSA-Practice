public class SubstringFunction {
    public static void main(String[] args) {
        String str="Palindrome";
//        substrFunction(str,0,6);
        String sStr=str.substring(0,5);
        System.out.println(sStr);
    }
    public static void substrFunction(String s,int si,int ei){
        for(int i=si; i<ei; i++){
            System.out.print(s.charAt(i));
        }
    }
}
