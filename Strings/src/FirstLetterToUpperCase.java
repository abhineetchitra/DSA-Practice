public class FirstLetterToUpperCase {
    public static void main(String[] args) {
        String s="heelo world";
        System.out.println(convert(s));
    }
    public static String convert(String s){
        StringBuilder sb = new StringBuilder("");
        // convert first letter
        char ch=Character.toUpperCase(s.charAt(0));
        sb.append(ch);
        for(int i=1; i<s.length();i++){
            if(s.charAt(i)==' '){
                sb.append(s.charAt(i));
                i++;
                sb.append(Character.toUpperCase(s.charAt(i)));
            } else sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
