import java.util.Arrays;

public class StringMergeSort {
    public static void main(String[] args) {
        String[] ar={"moon","earth","sun"};
        mergeSort(ar,0,ar.length-1);
        for(int i=0; i<ar.length; i++){
            System.out.print(ar[i]+" ");
        }
    }
    public static void mergeSort(String[] ar, int si, int ei){
        if(si>=ei) return;
        int mid=(si+ei)/2;
        mergeSort(ar,si,mid);
        mergeSort(ar,mid+1,ei);
        merge(ar,si,ei,mid);
    }
    public static void merge(String[] ar, int si, int ei, int mid){
        String[] temp= new String[ei-si+1];
        int i=si,j=mid+1,k=0;
        while (i<=mid && j<=ei){
            if(ar[i].compareTo(ar[j]) < 0){
                temp[k++]=ar[i++];
            }
            else temp[k++]=ar[j++];
        }
        //for remaining left elements
        while(i<=mid) temp[k++]=ar[i++];

        while(j<=ei) temp[k++]=ar[j++];

        //copy temp to org
        for(i=0, k=0; k< temp.length; k++, i++){
            ar[i]=temp[k];
        }
    }
}
