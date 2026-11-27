
import java.util.*;

public class Program1 {

    public static void main(String[] args) {

        ArrayDeque<String> ad = new ArrayDeque<String>();

        ad.add("Raja");

        ad.add("Rani");

        ad.add("Anu");

        ad.add("Banu");

        ad.add("Ravi");

        System.out.println(ad);

        while (!ad.isEmpty()) {

            System.out.println(ad.poll());

        }

        System.out.println(ad);

    }

}
