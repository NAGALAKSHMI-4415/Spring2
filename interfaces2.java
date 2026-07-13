interface M1 {
    default void person(String name, int age)
    {
        System.out.println(name + " " + age);
    }

    static void dog(String color)
    {
        System.out.println(color);
    }
}
class N1 implements M1
{
}

public class interfaces2 {
    public static void main(String[] args){
        M1 obj=new N1();
         obj.person("Nagu",23);
         M1.dog("white");

    }
}
