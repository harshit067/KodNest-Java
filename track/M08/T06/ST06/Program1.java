
import java.util.*;

class Student {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

public class Program1 {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Amit", 75.5);
        Student s2 = new Student(12, "Sumit", 85.5);
        Student s3 = new Student(11, "Vinit", 95.5);

        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println(hm);
        System.out.println("Keys");

        Set res1 = hm.keySet();

        Iterator itr1 = res1.iterator();
        while (itr1.hasNext()) {

            System.out.println(itr1.next());

        }

        System.out.println("Values....");

        Collection res2 = hm.values();

        Iterator itr2 = res2.iterator();

        while (itr2.hasNext()) {

            System.out.println(itr2.next());

        }

        System.out.println("Key_Values....");

        Set res3 = hm.entrySet();

        Iterator itr3 = res3.iterator();

        while (itr3.hasNext()) {

            System.out.println(itr3.next());

        }

        System.out.println(hm.get(1));

        System.out.println(hm.containsKey(20));

        System.out.println(hm.get(20));

    }
}
