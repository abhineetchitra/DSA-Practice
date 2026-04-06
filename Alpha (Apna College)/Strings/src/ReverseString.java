public class ReverseString {
    public static void main(String[] args) {
        String s="the sky is blue";
        System.out.println(reverseKaro(s));
    }
    public static String reverseKaro(String s){
        int n=s.length();
        StringBuilder fin=new StringBuilder();
        StringBuilder sb=new StringBuilder(s);
        sb.reverse();
        for(int i=0; i<n; i++){
            StringBuilder word=new StringBuilder();
            while(i<n && sb.charAt(i)!=' '){
                word.append(sb.charAt(i));
                i++;
            }
            word.reverse();
            if(word.length()>0){
                fin.append(" ").append(word);
            }
        }
        return s.length()>0 ? fin.substring(1): "";
    }
}
