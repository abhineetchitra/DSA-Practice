public class TilingProblem {
    public static void main(String[] args) {
        System.out.println(totWays(3));
    }
    public static int totWays(int n){
        if(n==0||n==1) return 1;
        int v=totWays(n-1);
        int h=totWays(n-2);
        return v+h;
    }
}
