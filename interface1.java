interface A2
{
    void demo();
    void java();
}
class B2 implements A2 {
    public void demo() {
        System.out.println("hello demo");
    }

    public void java() {
        System.out.println("hello moni");
    }
}
public class interface1
{
    public void main (String[]args){
        A2 obj=new B2();
        obj.demo();
        obj.java();
    }
}
