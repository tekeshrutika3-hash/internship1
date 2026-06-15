package Abstraction;
abstract class ATM {
    abstract void withdraw(double amt);

    abstract void checkbalance();
}
public class BankATM extends ATM {
    double bal = 10000.0;

    void withdraw(double amt) {
        if (amt <= bal) {
            bal -= amt;
            System.out.println("withdraw:" + amt);
        } else {
            System.out.println("Insufficient bal");
        }
    }

    @Override
    void checkbalance() {
        System.out.println("Remaining Balance:" +bal);
    }

    public static void main(String[] args) {
     BankATM b= new BankATM();
     b.withdraw(2000.00);
     b.checkbalance();
    }
}
