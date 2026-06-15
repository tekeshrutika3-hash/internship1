package ExceptionHandling;

public class Array
{
    public static void main(String[] args)
    {
        try
        {
            int arr[] = {1,2,3,4,5};
            System.out.println("Array length:" + arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
    }
}
