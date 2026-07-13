interface Fruit
{
    void apple(String name,double price);
    void mango(String name,double price);
}
class Fruits implements Fruit
{

    public void apple(String color,double price)
    {
        System.out.println(color+" "+price);
    }
    public void mango(String color,double price)
    {
        System.out.println(color+" "+price);
    }
}
public class interface6
{
    public static void main(String[]args){
        Fruit ff=new Fruits();
        ff.apple("green",120);
        ff.mango("yellow",80);
    }
}
