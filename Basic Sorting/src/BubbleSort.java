import java.util.Arrays;
public class BubbleSort {
    public static void sortAlgo(int[] arr){
        // outer loop for no. of turns
        for(int i=0; i<=arr.length-2; i++){
            // inner loop for swapping
            for(int j=0; j<= arr.length-2-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static String sortAlgoDes(int[] arr){
        int swaps=0;
        // outer loop for no. of turns
        for(int i=0; i<=arr.length-2; i++){
            if( i>0 && swaps==0){
                return "Already SOrted";
            }
            // inner loop for swapping
            for(int j=0; j<= arr.length-2-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swaps++;
                }
            }
        }
        return Arrays.toString(arr);
//        System.out.println(Arrays.toString(arr));
    }
//
//    public static void printArr(int[] arr){
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
//    }

    public static void main(String[] args){
        int[] arr={5,4,1,3,2};
        int[] arr2={5,6,7,8,9};

        sortAlgo(arr);
//        printArr(arr);
        System.out.println(sortAlgoDes(arr2));
//        printArr(arr);
    }
}
