public class PrintSubarr {
    public static void printSar(int[] num){
        int tp=0;
        for(int i=0; i< num.length; i++){
            System.out.print("("+num[i]+")");
            tp++;
            for(int j=i; j< num.length; j++){
                System.out.print("("+num[i]+","+num[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total subarr= "+tp);
    }

    public static void main(String[] args) {
        int [] num = {2,4,6,8,5};
        printSar(num);
    }
}
