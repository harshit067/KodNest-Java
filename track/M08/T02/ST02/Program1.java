
import java.util.List;
import java.util.*;

public class Program1 {

    public static void main(String[] args) {
        List<String> names = new ArrayList<String>();
        names.add("Anu");
        names.add("Manu");
        names.add("Kanu");
        System.out.println(names);
        names.add(1, "Sanu");
        System.out.println(names);
        names.set(2, "Kiran");
        System.out.println(names);
        names.remove(0);
        System.out.println(names);
    }
}
