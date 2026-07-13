interface C1
{
    void C1details(String cname,String address);
}
interface C2
{
    void C2details(String cname,double salary);
}
interface C3
{
    void C3details(String pname,String department);
}
class company implements C1,C2,C3
{
    public void C1details(String cname,String address)
    {
        System.out.println("companyname:"+cname+" "+"address"+address);
    }
    public void C2details(String cname,double salary)
    {
        System.out.println("comanyname:"+cname+" "+"salary"+salary);
    }
    public void C3details(String pname,String department)
    {
        System.out.println("department name:"+pname+" "+"department"+department);
    }

}
public class interface5
{
    public static void main(String[]args){
        company cc =new company();
        cc.C1details("Accenture","Bangalore");
        cc.C2details("dell",100000);
        cc.C3details("Nagalakshmi","SDE");
    }
}

