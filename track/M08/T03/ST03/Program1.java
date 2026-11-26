
import java.util.*;

class Student {

    @Override
    public boolean equals(Object obj) {
        Student s = (Student) obj;

        if (this.roll == s.roll && this.name == s.name) {
            return true;
        } else {
            return false;
        }
    }

    int roll;
    String name;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    void display() {
        System.out.println(roll);
        System.out.println(name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roll, name);
    }

    @Override
    public String toString() {
        return roll + " " + name;
    }
}

public class Program1 {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Raja");
        Student s2 = new Student(12, "Ravi");
        Student s3 = new Student(11, "Raja");

        HashSet<Student> hs = new HashSet<Student>();
        hs.add(s1);
        hs.add(s2);
        hs.add(s3);

        System.out.println(hs);
    }
}
