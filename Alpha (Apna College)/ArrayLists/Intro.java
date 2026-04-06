package ArrayLists;
import java.util.ArrayList;
public class Intro {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2=new ArrayList<>();
        list.add(1);
        list.add(2); //o(1)
        list.add(3);
        list.add(1,1); //o(n)
        System.out.println(list);
        
        // list.remove(0);      //o(n)
        // System.out.println(list);

        // int e=list.get(0);       o(1)
        // System.out.println(e);

        //set
        // list.set(2,30);     o(n)
        // System.out.println(list);

        // System.out.println(list.contains(2));          o(n)
        // System.out.println(list.contains(20));


        System.out.println(list.size());

        for(int i=list.size()-1; i>=0; i--){
            System.out.print(list.get(i));
        }
    }
}
