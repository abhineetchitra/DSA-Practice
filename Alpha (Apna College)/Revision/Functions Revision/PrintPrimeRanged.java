public class PrintPrimeRanged {
    public static boolean checkPrime (int n){
        boolean isPrime = true;
        if (n<2){
            isPrime=false;
        }
        else {
            for (int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    isPrime=false;
                }
            }
        }
        return isPrime;
    }
    public static void rangePrime (int n){
        for (int i=2; i<=n; i++){
            if (checkPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
    rangePrime(20);
    }
}
