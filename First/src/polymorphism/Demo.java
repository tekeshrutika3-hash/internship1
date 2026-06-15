package polymorphism;

public class Demo
{
    int cal(int a , int b)
    {
        return a + b;
    }
    int cal(int a, int b ,int c)
    {
        return a + b + c;
    }
    float cal(float a, float b)
    {
        return a + b;
    }
    public static void main(String[]args)
    {
        Demo d = new Demo();
        System.out.println(d.cal(10,20));
        System.out.println(d.cal(14,15));
        System.out.println(d.cal(24,25,26));

    }
}
