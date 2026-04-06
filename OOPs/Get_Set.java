public class Get_Set{
    public static void main(String[] args) {
        Pen2 p1=new Pen2();
        p1.setColor("red");
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.getTip());
    }
}
class Pen2{
    private String color;
    private int tip;

    String getColor(){
        return this.color;
    }
    int getTip(){
        return this.tip;
    }
    void setColor(String newcolor){
        this.color=newcolor;
    }
    void setTip(int newTip){
        this.tip=newTip;
    }
}
