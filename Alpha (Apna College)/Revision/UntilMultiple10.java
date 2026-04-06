import java.util.Scanner;

public class UntilMultiple10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            int n= sc.nextInt();
            if(n%10==0){
                break;
            }
            System.out.println(n);
        }
    }
}
