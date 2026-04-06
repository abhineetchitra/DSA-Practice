public class NthFibonacci {
    public static void main(String[] args) {
        int n=6;
        System.out.println(fib(n));
    }
    public static int fib(int n){
        if(n==1||n==0){
            return n;
        }
        int fbN=fib(n-1)+fib(n-2);
        return fbN;
    }
}
