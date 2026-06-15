package string;

public class Demo {
    public static void main(String[]args)
    {
        String demo = "Code Crafter";
        System.out.println(demo.substring(0, 4));
        System.out.println(demo.substring(5, 11));
        String name="  Shruti ";
        System.out.println(name.trim());
        System.out.println(name);
        System.out.println(demo.equals(name));
        String first = "java";
        String second = "Java";
        System.out.println(first.equals(second));
        System.out.println(first.equalsIgnoreCase(second));
        String demo1 = "Hello World";
        System.out.println(demo.replace ('e','a'));

    }
}
