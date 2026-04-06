public class PowerNDivideNCon {
    public static void main(String[] args) {
        System.out.println(aToN(2,5));
    }
    public static double aToN(int a, int n){
        if(n%2==0){
            return Math.pow(a,n/2)*Math.pow(a,n/2);
        }
        return Math.pow(a,n/2)*Math.pow(a,n/2)*a;
    }
}