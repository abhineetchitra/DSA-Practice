public class BinaryToDecimal {
    public static void binDec (int n){
        int pow=0;
        int decNum=0;
        while (n>0){
            int lD = n%10;
            decNum = decNum + (lD * (int)Math.pow(2,pow));
            n=n/10;
            pow++;
        }
        System.out.println(decNum);
    }

    public static void main(String[] args) {
        binDec(111);
    }
}
