package Collection;

import java.util.ArrayList;

public class StudentRec1 {
    int id;
    String name;

    StudentRec1(int a, String n) {
        this.id = a;
        this.name = n;
    }

    public static void main(String[] args) {
        StudentRec1 sr = new StudentRec1(1, "shruti");
        StudentRec1 sr1= new StudentRec1(2, "sanika");
        StudentRec1 sr2 = new StudentRec1(3, "riya");
        StudentRec1 sr3 = new StudentRec1(4,"siya");
        StudentRec1 sr4 = new StudentRec1(2,null);
        ArrayList<StudentRec1> al = new ArrayList<>();
        al.add(sr);
        al.add(sr1);
        al.add(sr2);
        al.add(sr3);
        al.add(sr4);
        al.remove(2);
        al.set(1,sr2);
        for(StudentRec1 m : al)
        {
            System.out.println(m.id + " " + m.name);
        }
    }
}
