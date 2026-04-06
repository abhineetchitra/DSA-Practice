public class CheckRepeatingArray {
    public static boolean findRepeatNum(int [] arr){
        int count=0;
        for(int i=0; i< arr.length; i++){
            int target = arr[i];
            for(int j = 0; j< arr.length; j++){
                if (target==arr[j]){
                    count++;
                }
            }
            if(count>1){
                return true;
            }
            count=0;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        System.out.println(findRepeatNum(arr));
    }
}
