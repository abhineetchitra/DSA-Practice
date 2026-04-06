import java.util.Scanner;
public class NumRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int u=0;
        while(n>0){
            int a=n%10;
            u=u*10+a;
            n=n/10;
        }
        System.out.println(u);
    }
}
