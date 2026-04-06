public class FirstOccurence {
    public static void main(String[] args) {
        int[] ar={4,5,6,2,18,4};
        System.out.println(giveFirst(ar,0,2));
    }
    public static int giveFirst(int[] ar, int i, int key){
        if(i==ar.length-1) return -1; //base
        if(ar[i]==key) return i;
        return giveFirst(ar,i+1,key);
    }
}
