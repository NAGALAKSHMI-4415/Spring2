interface Fruits1
{
    default void apple()
    {
        System.out.println("Apple is in green color");
    }
    static void mango()
    {
        System.out.println("Mango is very sweet");
    }
}
class Fruit2 implements Fruits1
{

}
public class interface7
{
    public static void main(String[]args){
        Fruits1 f=new Fruit2();
        f.apple();
        Fruits1.mango();
    }
}

