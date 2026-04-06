public class SortedRotatedArray {
    public static void main(String[] args) {
        int[]arr={4,5,6,7,1,2,3};
        System.out.println(search(arr,3,0,arr.length-1));
    }
    public static int search(int[]arr, int key, int start, int end){
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]==key) {
                return mid;
            }
            //check if left side is sorted
            if (arr[start]<=arr[mid]){
                if(arr[start]<=key && key<arr[mid]){
                    end=mid-1;
                }
                else start=mid+1;
            }
            else {
                if(key>arr[mid] && key<=arr[end]){
                    start=mid+1;
                }
                else end=mid-1;
            }
        }
        return -1; //if not found
    }
}
