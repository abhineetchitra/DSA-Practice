import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Num");
        int num = sc.nextInt();
        if (num>0) {
            System.out.println("Num is Positive");
        } else if (num<0) {
            System.out.println("Num is Negative");
        } else
            System.out.println("Neither + nor -");
    }
}