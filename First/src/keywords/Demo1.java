package keywords;

public class Demo1
{
    String name;
    int age;
    Demo1()
    {
        this("Code Crafters", 20);
        System.out.println("Default constructor is called");

    }


    Demo1(String n , int a)
    {
        this.name = n;
        this.age = a;
        this.show();
    }
    void show()
    {
        System.out.println("Name:" + this.name + "Age:" + this.age);
    }

    public static void main(String[] args)
    {
        Demo1 d1 = new Demo1();
    }
}
