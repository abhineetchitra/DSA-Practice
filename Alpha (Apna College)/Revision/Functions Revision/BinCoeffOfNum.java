public class BinCoeffOfNum {
    public static int factorial(int n){
        int f=1;
        for(int i=1; i<=n; i++){
            f=f*i;
        }
        return f;
    }
    public static int binCoeff (int n, int r){
        int a = factorial(n);
        int b = factorial(r);
        int c = factorial(n-r);
        int binCoeff = a / (b * c);
        return binCoeff;
    }

    public static void main(String[] args) {
        System.out.println(binCoeff(5,2));
    }
}
