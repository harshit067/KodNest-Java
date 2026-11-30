
import java.util.*;

public class Program1 {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        System.out.println(al);
        System.out.println(" ");

        ListIterator it = al.listIterator();
        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }
        System.out.println(" ");

        while (it.hasPrevious()) {
            System.out.println(it.previous() + " ");
        }
    }
}
