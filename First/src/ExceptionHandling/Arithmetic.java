package ExceptionHandling;
public class Arithmetic
{
    public static void main(String[] args)
    {
        try
        {
            int data = 20 / 0;
        }
        catch (ArithmeticException e)
        {
            System.out.println("can not devide by zero!" + e);
        }

    }
}
