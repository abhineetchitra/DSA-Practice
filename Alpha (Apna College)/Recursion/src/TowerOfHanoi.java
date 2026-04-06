public class TowerOfHanoi {
    public static void main(String[] args) {
        tOI(3,'A','B','C');
    }
    public static void tOI(int n, char source, char helper, char dest){
        //base case
        if(n==1){
            System.out.println("move disk 1 from"+ source+ "to" + dest);
            return;
        }
        tOI(n-1,source,dest,helper);
        System.out.println("move disk " + n +" from"+ source+ "to" + dest);
        tOI(n-1,helper,source,dest);
    }
}
