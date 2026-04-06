import java.util.*;
public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int n = sc.nextInt();
        boolean isprime = true;
        while (n < 2) {
            System.out.println("invalid");
            return;
        }
            for (int i = 2; i <= n-1; i++) {
                if (n % i == 0) {
                    isprime = false;
                }
            }
            if (isprime == true) {
                System.out.println("prime");
            } else {
                System.out.println("not prime");
            }
        sc.close();
        }
    }

