public class Class_Obj {
    public static void main (String [] args){
        Pen p1 = new Pen();
        p1.setColor("blue");
        p1.setTip(5);
        p1.color="red";
        System.out.println(p1.color);
    }
}
class Pen {
    String color;
    int tip;

    void setColor(String newColor){
        color=newColor;
    }
    void setTip (int newTip){
        tip=newTip;
    }
}