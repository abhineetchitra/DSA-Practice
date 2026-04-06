public class MaxSubArraySumBruteForce {
    public static void subArray(int[] arr){
        int sum = 0, max=Integer.MIN_VALUE;
        for(int i=0; i< arr.length; i++){
            for(int j=i; j< arr.length; j++){
                sum = sum + arr[j];
                System.out.print(sum + " ");
            }
            if(sum>max){
                max=sum;
            }
            sum=0;
            System.out.println();
        }
        System.out.println("Max sum= "+max);
    }

    public static void main(String[] args) {
        int [] arr={1,-2,6,-1,3};
        subArray(arr);
    }
}
