package Collection;

import java.util.ArrayList;

public class OnlineShop
{
    public static void main(String[] args)
    {
        ArrayList<String> cart = new ArrayList<>();
        cart.add("harpic");
        cart.add("cleaner");
        cart.add("handwash");
        cart.add("soap");
        cart.add(null);
        System.out.println("the cart elements........." + cart);
        cart.set(1,"harpic");
        System.out.println("Updating elements......." + cart);
        cart.remove(null);
        System.out.println("removing elements......." + cart);
        for(String i:cart)
        {
            System.out.println(i);
        }

    }
}
