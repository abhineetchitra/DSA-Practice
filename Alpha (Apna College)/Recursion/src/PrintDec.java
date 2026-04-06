public class PrintDec {
    public static void main(String[] args) {
        int n=10;
        decOrder(n);
    }
    public static void decOrder(int n){
        if(n==1){
            System.out.println("1");
            return;
        }
        System.out.print(n+" ");
        decOrder(n-1);
    }
}
