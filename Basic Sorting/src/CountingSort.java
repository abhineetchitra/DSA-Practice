import java.util.Arrays;

public class CountingSort {
    public static void sortAlgo(int[] arr){
        //finding largest
        int max=arr[0];
        for(int i=0; i<arr.length; i++){
            max=Math.max(arr[i], max);
        }
        //creating count array
        int [] c= new int[max+1];
        for(int i=0; i< arr.length; i++){
            c[arr[i]]++; //counting the element of arr each time it occurs
        }
        //sorting the array
        int index=0;
        for(int i=0; i<c.length; i++){
            while (c[i]>0){
                arr[index]=i; //putting the value of i, in the org array at position index
                index++; // iterating to the next position
                c[i]--; // decreasing the element count
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] arr={1,4,1,3,7};
        sortAlgo(arr);
    }
}
