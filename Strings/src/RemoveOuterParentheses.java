public class RemoveOuterParentheses {
    public static void main(String[] args) {
        String s="(()())(())(()(()))";
        System.out.println(removeThem(s));
    }
    public static String removeThem(String s){
        StringBuilder sb=new StringBuilder("");
        int count=0;
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch=='(' && count++ > 0) sb.append(ch);
            if(ch==')' && count-- > 1) sb.append(ch);
        }
        return sb.toString();
    }
}
