interface parent1
{
    void parentdemo(String color);
}
interface parent2
{
    void childdemo (float height);
}
class child1 implements parent1,parent2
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
public class interface4
{
    public static void main(String[]args){
        child1 g=new child1();
        g.parentdemo("white");
        g.childdemo(5.5f);
    }
}
