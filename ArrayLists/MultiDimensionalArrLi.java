package ArrayLists;

import java.util.ArrayList;

public class MultiDimensionalArrLi {
    public static void main(String[] args) {
        // ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        // ArrayList<Integer> l1 = new ArrayList<>();
        // l1.add(1); l1.add(2);
        // mainList.add(l1);
        // ArrayList<Integer> l2 = new ArrayList<>();
        // l2.add(3); l2.add(4);
        // mainList.add(l2);
        // System.out.println(mainList);

        // for(int i=0; i<mainList.size(); i++){
        //     ArrayList <Integer> curr=mainList.get(i);
        //     for(int j=0; j<curr.size(); j++){
        //         System.out.println(curr.get(j));
        //   }
        // }

        //  ArrayList<ArrayList<Integer>> mainList=new ArrayList<>();

        //  ArrayList<Integer> l1=new ArrayList<>();
        //  l1.add(1); l1.add(2); l1.add(3); l1.add(4); l1.add(5);
        //  mainList.add(l1);
         
        //  ArrayList<Integer> l2=new ArrayList<>();
        //  l2.add(2); l2.add(4); l2.add(6); l2.add(8); l2.add(10);
        //  mainList.add(l2);

        //  ArrayList<Integer> l3=new ArrayList<>();
        //  l3.add(3); l3.add(6); l3.add(9); l3.add(12); l3.add(15);
        //  mainList.add(l3);


        ArrayList<ArrayList<Integer>> main=new ArrayList<>();

        ArrayList<Integer> l1=new ArrayList<>();
        ArrayList<Integer> l2=new ArrayList<>();
        ArrayList<Integer> l3 =new ArrayList<>();

        for(int i=1; i<=5; i++){
            l1.add(i);
            l2.add(i*2);
            l3.add(i*3);
        }

        main.add(l1); main.add(l2); main.add(l3);

         for(int i=0; i<main.size(); i++){
            ArrayList<Integer> curr= main.get(i);
            for(int j=0; j<curr.size(); j++){
                System.out.print(curr.get(j)+" ");
            }
            System.out.println();
         }

    }
    
}
