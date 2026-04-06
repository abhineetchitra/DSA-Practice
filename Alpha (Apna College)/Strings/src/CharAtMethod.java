public class CharAtMethod {
    public static void chMethod(String str){
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i)+" ");
        }
    }
    public static void main(String[] args) {
        String str="yo yo honey singh";
        chMethod(str);
    }
}
