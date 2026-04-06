public class CallByValueEx {
    public static void swap(int a, int b) {
        int temp = a;
        a=b;
        b=temp;
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        return;
    }

    public static void main(String[] args) {
        int a=5;
        int b=11;
        swap(a,b);
        System.out.println("a: " + a);
        System.out.println("b: " + b);
    }
}
