import java.util.Arrays;

public class SelectionSort {
    public static void sortAlgo(int[] arr){
        for(int i=0; i<=arr.length-2; i++){
            int minPos=i;
            for(int j=i+1; j<= arr.length-1; j++){
                if(arr[j]<arr[minPos]){
                    minPos=j;
                }
            }
            //swap
            int temp=arr[i];
            arr[i]=arr[minPos];
            arr[minPos]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int [] arr={5,4,1,3,2};
        sortAlgo(arr);
    }
}