
import java.util.*;

class Student implements Comparable<Student> {

    int roll;
    String name;
    double mark;

    Student(int roll, String name, double mark) {
        this.roll = roll;
        this.name = name;
        this.mark = mark;
    }

    @Override
    public int compareTo(Student obj) {
        return this.roll - obj.roll;
    }

    @Override
    public String toString() {
        return "Student [roll=" + roll + ", name=" + name + ", mark=" + mark + "]";
    }

}

public class Program2 {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Raja", 85.5);
        Student s2 = new Student(13, "Rani", 55.5);
        Student s3 = new Student(12, "Randhir", 95.5);

        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);

        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
