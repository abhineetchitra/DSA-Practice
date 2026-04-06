public class LastOccurence {
    public static void main(String[] args) {
        int[] ar={4,5,6,2,18,4};
        System.out.println(giveFirst(ar,ar.length-1,4));
    }
    public static int giveFirst(int[] ar, int i, int key){
        if(i==0) return -1; //base
        if(ar[i]==key) return i;
        return giveFirst(ar,i-1,key);
    }
}
