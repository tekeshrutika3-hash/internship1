package keywords;

class parent1 {
    int a = 10;

    parent1(int number) {
        System.out.println("parent class constructor called..." + number);
    }

    int calculateSquare(int number) {
        return number * number;
    }
}
public class parent0 extends parent1 {
    int number;

    parent0(int n)
    {
        //parent class method is called using super keyword
        super(n);
        System.out.println("Parent class method called:" + super.calculateSquare(n));

        this.number = n;
        System.out.println("this is current class variable" + this.number);
        System.out.println("this is parent class variable" + super.a);
    }

    public static void main(String[] args) {
        parent1 p = new parent1(20);
    }
}
