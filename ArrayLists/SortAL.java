package ArrayLists;
import java.util.ArrayList;
import java.util.Collections;

public class SortAL {
    public static void main(String[] args) {
    ArrayList<Integer> l = new ArrayList<>();
        l.add(2);
        l.add(5);
        l.add(9);
        l.add(3);
        l.add(6);
        System.out.println(l);
        Collections.sort(l);   //ascending
        System.out.println(l);   

        Collections.sort(l, Collections.reverseOrder()); //descending
        System.out.println(l);
    }
}
