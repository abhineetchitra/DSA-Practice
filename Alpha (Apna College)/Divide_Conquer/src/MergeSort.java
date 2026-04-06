import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr={6,3,9,5,2,8};
        mergeSort(arr,0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void mergeSort(int[] arr, int si, int ei){
        //base case
        if(si>=ei) return;
        int mid=(si+ei)/2;
        //divide and sort
        mergeSort(arr,si,mid); //for left side
        mergeSort(arr,mid+1,ei); //for right side
        merge(arr,si,mid,ei); // merge them back
    }
    public static void merge(int[] arr, int si, int mid, int ei){
        int i=si;
        int j=mid+1;
        int k=0;
        //temp arr
        int[] temp= new int[ei-si+1];

        //compare which is smaller
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k++]=arr[i++];
            }
            else {
                temp[k++]=arr[j++];
            }
        }
        //now if any elements remains left on both sides
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //copy elements from temp to org
        for(i=si, k=0; k<temp.length; i++, k++){
            arr[i]=temp[k];
        }
    }
}
