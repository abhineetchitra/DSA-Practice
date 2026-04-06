import java.util.Arrays;

public class ReverseArray {
    public static void revArr(int[] arr){
        int temp; int start= 0, end=arr.length-1;
        while (start<end){
            temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int [] arr= {1,4,5,4,3,7,2};
        System.out.println("org array: " + Arrays.toString(arr));
        revArr(arr);
//        System.out.println("reversed array: "+ Arrays.toString(arr));
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
