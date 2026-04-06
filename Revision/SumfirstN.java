import java.util.Scanner;

public class SumfirstN {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int c=1;
        int sum=0;
        while (c<=n) {
            sum=sum+c;
            System.out.println(sum);
            c++;
        }
    }
}
