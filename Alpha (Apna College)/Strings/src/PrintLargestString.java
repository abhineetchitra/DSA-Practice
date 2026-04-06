public class PrintLargestString {
    public static void main(String[] args) {
        String[] fruits={"apple", "mango", "banana"};
        String larg=fruits[0];
        for(int i=1; i< fruits.length;i++){
            if(larg.compareTo(fruits[i])<0){
                larg=fruits[i];
            }
        }
        System.out.println(larg);
    }
}
