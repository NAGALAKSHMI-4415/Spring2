interface parent
{
    void parentdemo(String color);
}
interface child extends  parent
{
    void childdemo (float height);
}
class grandchild implements child
{
    public void parentdemo(String color)
    {
        System.out.println(color);
    }
    public void childdemo(float height)
    {
        System.out.println(height);
    }

}
public class interface3
{
    public static void main(String[]args){
        grandchild g=new grandchild();
        g.parentdemo("white");
        g.childdemo(5.5f);
    }
}
