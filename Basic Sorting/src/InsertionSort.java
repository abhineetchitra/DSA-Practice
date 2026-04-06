import java.util.Arrays;

public class InsertionSort {
    public static void sortAlgo(int[] arr){
        // starting with 1 cause 0 index is already sorted
        for(int i=1; i<=arr.length-1; i++){
            int key=arr[i];
            int prev=i-1;
            while (prev>=0 && arr[prev]>key){
                //shifting
                arr[prev+1]=arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1]=key;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] arr={5,4,1,3,2};
        sortAlgo(arr);
    }
}
