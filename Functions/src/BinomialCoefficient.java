import java.util.Scanner;

public class BinomialCoefficient {
    public static int factorial(int n) {
        int f=1;
        for (int i=1; i<=n; i++) {
            f=f*i;
        }
        return f;
    }
    public static int binoCoeff(int n, int r) {
        int nF= factorial(n);
        int rF= factorial(r);
        int nmr= factorial(n-r);
        int bC =nF/(rF*nmr);
        return bC;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(binoCoeff(5,2));
    }
}
