public class BinaryString {
    public static void main(String[] args) {
        String s ="";
        display(s,0,3);
    }
    public static void display(String s, int last, int n){
        if(n==0){
            System.out.println(s);
            return;
        }
        //if last is 1
        display(s+"0",0,n-1);
        //if last is 0
        if(last==0){
            display(s+"1",1,n-1);
        }
    }
}
