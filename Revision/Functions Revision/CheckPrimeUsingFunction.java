public class CheckPrimeUsingFunction {
    public static boolean prime (int n){
        boolean isPrime =true;
        if (n<2){
            isPrime=false;
//        } else if (n==2) {
//            isPrime=true;
        }
        else {
            for (int i=2; i<=Math.sqrt(n); i++){
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        return isPrime;
    }

    public static void main(String[] args) {
        System.out.println(prime(4));
    }
}
