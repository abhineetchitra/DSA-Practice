import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int [] arr={6,3,9,8,2,5};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void quickSort(int[] arr, int si, int ei){
        if(si>=ei) return;
        int p=partition(arr, si, ei);
        quickSort(arr, si, p-1); //left side
        quickSort(arr, p+1, ei); //right
    }
    public static int partition(int[] arr, int si, int ei){
        int pivot = arr[ei];
        int i=si-1;
        //swap elements lesss than pivot
        for(int j=si; j<=ei; j++){
            if(arr[j]<arr[ei]){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        //placing pivot to correct pos
        i++;
        int temp=arr[i];
        arr[i]=arr[ei];
        arr[ei]=temp;

        return i;
    }
}
