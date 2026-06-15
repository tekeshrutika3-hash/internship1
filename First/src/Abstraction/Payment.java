package Abstraction;

interface OnlineShopping
{
    abstract void checkStock();
    abstract void processPayment();
    abstract void updateInventory();
    abstract void generatesinvoice();

}
public class Payment implements OnlineShopping {
    int amount;
    int stock = 10;
    int quntity = 4;
    int price = 1000;

    public void checkStock() {
        if (quntity <= stock) {
            System.out.println("Stock is available!!");
        }
    }

    public void processPayment() {
        amount = quntity * price;
        System.out.println("The payment is done:" + amount);
    }

    public void updateInventory() {
        stock = stock - quntity;
        System.out.println("The remaining stock is:" + stock);
    }

    public void generatesinvoice()

    {
        System.out.println("The invoice is generated successfully!!");
    }

    public static void main(String[] args) {
        Payment p = new Payment();
        p.checkStock();
        p.processPayment();
        p.generatesinvoice();
        p.updateInventory();
    }
}
