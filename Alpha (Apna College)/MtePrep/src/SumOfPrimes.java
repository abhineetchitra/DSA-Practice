public class SumOfPrimes {
    public static void main(String[] args) {
        System.out.println(sumPrime(10));
    }
    public static boolean checkPrime(int n){
        boolean isPrime=true;
        if(n<=1) return false;
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static int sumPrime(int n){
        int sum=0;
        for(int i=2; i<=n; i++){
            if(checkPrime(i)){
                sum+=i;
            }
        }
        return sum;
    }
}

