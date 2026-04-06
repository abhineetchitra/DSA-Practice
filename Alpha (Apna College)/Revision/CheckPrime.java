import java.util.*;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();

        if (n==2){
            System.out.println("prime");
        } else if (n<2) {
            System.out.println("no");
        } else {
            boolean isPrime=true;
            for (int i=2; i<=Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                }
            }
            if (isPrime) {
                System.out.println("prime");
            }
            else {
                System.out.println("noo");
            }
        }
    }
}
