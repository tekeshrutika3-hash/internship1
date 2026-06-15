package constructor;

public class demo
{
    public demo(int a,int b,int c)
    {
        System.out.println(c);
        c = a + b;
    }
    public static void main(String[]args)
    {
        demo d=new demo(1,2,3);
    }
}
