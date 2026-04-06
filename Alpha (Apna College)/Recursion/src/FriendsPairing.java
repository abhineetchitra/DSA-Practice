public class FriendsPairing {
    public static void main(String[] args) {
        System.out.println(pair(3));
    }
    public static int pair(int n){
        //base case
        if(n==1||n==2){
            return n;
        }
        int single=pair(n-1);
        int paired=pair(n-2)*(n-1);
        return single+paired;
    }
}
