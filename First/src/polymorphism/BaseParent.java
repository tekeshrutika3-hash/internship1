package polymorphism;

public class BaseParent
{
    Double show(float r)
    {
        return 3.14 * r * r;
    }
}
class Base extends BaseParent
{
    int show(int r)
    {
        return 2 * r;
    }
    public static void main(String[]args)
    {
        BaseParent bp = new BaseParent();
        System.out.println(bp.show(7));

        bp = new Base();
        System.out.println(bp.show(8));
}
}
