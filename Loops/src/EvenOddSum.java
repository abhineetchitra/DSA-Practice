import java.util.*;
public class EvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int evenSum=0, oddSum=0;

        while (true) {
            System.out.println("Enter number (0 to STOP)");
            int n= sc.nextInt();
            if (n==0) {
                return;
            }
            if (n%2==0){
                evenSum+=n;
                System.out.println("Sum of even numbers: "+ evenSum);
            } else {
                oddSum+=n;
                System.out.println("Sum of odd numbers: "+ oddSum);
            }
        }
    }
}
