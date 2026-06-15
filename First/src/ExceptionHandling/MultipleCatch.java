package ExceptionHandling;

public class MultipleCatch {
    public static void main(String[] args) {
        try {
            int data = 10 / 0;
            System.out.println(data);
        } catch (NullPointerException e) {
            System.out.println(e);
        } catch (ArithmeticException e) {
            System.out.println(e);
        }

    }
}