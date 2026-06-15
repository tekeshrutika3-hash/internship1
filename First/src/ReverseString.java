import java.lang.String;
public class ReverseString
{
    public static void main(String[]args)
    {
        String s = new String("code crafter");

        for(int i = s.length() - 1; i >= 0; i--)
        {
            System.out.println(s.charAt(i));
        }
    }
}
