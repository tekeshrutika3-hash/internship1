package ExceptionHandling;

public class Dummpy
{
    public static void main(String[] args)
    {
        String s = null;
        try
        {
            System.out.println("Before exception");
            System.out.println(s.length());
            System.out.println("After exception");
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println("Before executed");
            System.exit(0);
            System.out.println("After executed");
        }
    }
}