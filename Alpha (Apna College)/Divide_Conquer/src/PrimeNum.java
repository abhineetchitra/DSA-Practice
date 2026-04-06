public class PrimeNum {
    public static void main(String[] args) {
        int n=8;
        prime(n);
    }
    public static void prime(int n){
        boolean isPrime=true;
        if(n==2) System.out.println("prime");
        if(n<2) System.out.println("no tprime");
        else {
            for(int i=2; i<=Math.sqrt(n); i++){
                if(n%i==0) isPrime=false;
            }
        }
        if(isPrime) System.out.println("prime");
        else System.out.println("not prime");
    }
}
