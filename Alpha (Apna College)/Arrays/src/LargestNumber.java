public class LargestNumber {
    public static int findLargest(int[] num){
        int largest=Integer.MIN_VALUE;
        for(int i=0; i<num.length; i++){
            if(num[i]>largest){
                largest=num[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] num= {-4,-9,-6,-7,-2,-4};
        System.out.println("largest num is:" + findLargest(num));
    }
}
