public class LinearSearch {
    public static int searchLinear(int[] num, int target){
        for(int i=0; i<num.length; i++){
            if (num[i] == target){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int [] num = {1,5,43,7,2,10,7};
        int target = 1;
        int index = searchLinear(num,target);
        if(index==-1){
            System.out.println("not found");
        }
        else {
            System.out.println("target found at index:"+ index);
        }
    }
}
