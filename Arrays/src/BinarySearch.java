public class BinarySearch {
    public static int searchBinary(int[] num, int key) {
        int start=0, end= num.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(num[mid]==key){
                return mid;
            }
            if(num[mid]<key){
                start=mid+1;
            } else {
                end=mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int [] num = {1,3,5,7,9,11};
        int key=7;
        int index=searchBinary(num,key);
        if (index==-1){
            System.out.println("not found");
        }
        else {
            System.out.println("found at:" + index);
        }
    }
}
