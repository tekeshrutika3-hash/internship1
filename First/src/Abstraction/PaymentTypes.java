package Abstraction;

import java.util.concurrent.Callable;

interface Payments
{
    void pay(double amount);
}
class CreditCard implements Payments
{
    public void pay(double amount)
    {
        System.out.println("....................");
        double charge = amount + (amount * 2 / 100);
        System.out.println("Amount:" + amount);
        System.out.println("2% charge:" + (amount * 2 / 100));
        System.out.println("Total Payment:" + charge);
        System.out.println("....................");
    }
}
class UPI implements Payments
{
    public void pay(double amount)
    {
        System.out.println("Amount Paid:" + amount);
        System.out.println(".....................");
    }
}
class Debitcard implements Payments
{
    @Override
    public void pay(double amount)
    {
        double cashback = amount * 1 / 100;
        System.out.println("Amount:" + amount);
        System.out.println("CashBack:" + cashback);
        System.out.println("final amount:" + (amount - cashback));
        System.out.println("-------------------------------------");
    }
}
public class PaymentTypes
{
    public static void main(String[] args)
    {
        CreditCard c = new CreditCard();
        c.pay(1000);
        UPI u = new UPI();
        u.pay(1000);
        Debitcard d = new Debitcard();
        d.pay(1000);
    }
}
