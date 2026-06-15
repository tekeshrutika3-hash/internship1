package Interface;

interface Child1
{
   void show();

}
class Demo5 implements Child1
{
       @Override
       public void show()
       {
           System.out.println("hello");


       }

       public static void main(String[] args)
       {
           Demo5 c = new Demo5();
           c.show();




       }

}
