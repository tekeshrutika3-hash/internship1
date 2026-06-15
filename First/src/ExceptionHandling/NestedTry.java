package ExceptionHandling;

public class NestedTry {
    public static void main(String[] args) {
        try {
            int data = 10 / 0;
            System.out.println(data);
            try {
                String s = "hello";
                System.out.println(s.length());
            } catch (Exception e) {
                System.out.println(e);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
