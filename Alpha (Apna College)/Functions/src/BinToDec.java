public class BinToDec {
    public static int binToDec (int binNum) {
        int decNum=0;
        int pow=0;
        while (binNum>0) {
            int lD = binNum % 10;
            decNum = decNum + (lD * (int) Math.pow(2,pow));
            pow++;
            binNum = binNum/10;
        }
        return decNum;
    }
    public static int decToBin (int decNum) {
        int binNum =0;
        int pow =0;
        while (decNum>0) {
            int rem = decNum % 2;
            binNum = binNum + (rem * (int) Math.pow(10,pow));
                pow++;
                decNum=decNum/2;
            }
        return binNum;
    }

    public static void main(String[] args) {
        System.out.println(binToDec(111));
        System.out.println(decToBin(11));
    }
}
