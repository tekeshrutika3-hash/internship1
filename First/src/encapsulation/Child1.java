package encapsulation;
class Demo4 {
    private String name;
    private String username;
    private String password;


    public String getUsername() {
        return name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
    public class
    Child1 extends Demo4 {
       Child1() {
           super.setName("shruti");
           super.setPassword("@SHRUTI0214");
           super.setUsername("shruti14");
           this.show();
       }

       void show() {
           System.out.println("Name:" + super.getName());
           System.out.println("Username:" + super.getUsername());
           System.out.println("Password:" + super.getPassword());


       }

       public static void main(String[] args)
       {
           Child1 d2 = new Child1();

       }
   }



