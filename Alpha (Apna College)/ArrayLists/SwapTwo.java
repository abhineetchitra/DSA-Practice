package ArrayLists;
import java.util.ArrayList;
public class SwapTwo {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(2);
        l.add(5);
        l.add(9);
        l.add(3);
        l.add(6);
        System.out.println(l);
        int temp=l.get(1);
        l.set(1, l.get(3));
        l.set(3,temp);
        System.out.println(l);
    }
}
