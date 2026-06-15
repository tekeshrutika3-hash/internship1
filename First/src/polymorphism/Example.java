package polymorphism;

public class Example
{
    int diameter(int radius)
    {
        return 2 * radius;
    }
    Double area(float radius)
    {
        return 3.14 * radius * radius;
    }
    public static void main(String[]args)
    {
        Example e = new Example();
        System.out.println(e.diameter(5));
        System.out.println(e.area(6));


    }
}
