import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter year");
        int yr = sc.nextInt();
        if ((yr % 400 == 0) || (yr % 4 == 0 && yr % 100 != 0)) {
            System.out.println("Leap"); }
        else {
            System.out.println("not leap");
        }
    }
}
