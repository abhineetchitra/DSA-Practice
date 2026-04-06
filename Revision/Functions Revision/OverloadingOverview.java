public class OverloadingOverview {
    // overloading using diff parameters
//    public static int sum (int a, int b){
//        return a+b;
//    }
//    public static int sum (int a, int b, int c){
//        return a+b+c;
//    }
    // overloading using diff data types

    public static int summ (int a, int b){
        return a+b;
    }
    public static float summ (float a, float b){
        return a+b;
    }

    public static void main(String[] args) {
//        System.out.println(sum(4,2));
//        System.out.println(sum(4,2,1));
        System.out.println(summ(4,2));
        System.out.println(summ(4f,2.2f));
    }
}
