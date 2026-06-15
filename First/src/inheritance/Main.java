package inheritance;
class Parent
{
 void demo()
 {
     System.out.println("parent class");
 }
}
class Child1 extends Parent
{
    void show()
    {
        System.out.println("This is a Child1 class");
    }
}
class Child2 extends Parent
{
    void display()
    {
        System.out.println("This is a Child2 class");
    }
}
public class Main
{
    public static void main(String[]args)
    {
        Child1 c1 = new Child1();
        c1.show();
        c1.demo();
        Child2 c2 = new Child2();
        c2.demo();
        c2.display();
    }
}