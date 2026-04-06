import java.util.*;
public class CheckPrime {
    public static void main(String[] args) {
        boolean a = true;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 2) {  // Handling numbers less than 2
            System.out.println("invalid");
            return;
        }

            for (int i = 2; i < n; i++) {
                 if (n % i == 0) {
                    a = false;
                }
            }
            if (a == false) {
                System.out.println("not prime");
            } else {
                System.out.println("prime");
            }
        }
        }
