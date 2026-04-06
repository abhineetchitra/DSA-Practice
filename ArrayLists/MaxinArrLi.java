package ArrayLists;
import java.util.ArrayList;
public class MaxinArrLi {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(2);
        l.add(5);
        l.add(1);
        int max=l.get(0);
        for(int i=1; i<l.size(); i++){
            if(l.get(i)>max) max= l.get(i);
        }
        System.out.println(max);
    }
}
