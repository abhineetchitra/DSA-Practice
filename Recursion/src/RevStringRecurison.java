public class RevStringRecurison {
    public static void main(String[] args) {
        String s="hello";
        reverse(s,0);
    }
    public static void reverse(String s, int i){
        if(i==s.length()-1){
            System.out.print(s.charAt(i));
            return;
        }
        reverse(s,i+1);
        System.out.print(s.charAt(i));
    }
}
