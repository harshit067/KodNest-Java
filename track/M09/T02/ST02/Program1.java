
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Program1 {

    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\Lenovo\\OneDrive\\Desktop\\FileHandling\\Input.txt";
        String path2 = "C:\\Users\\Lenovo\\OneDrive\\Desktop\\FileHandling\\Output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;

        while ((data = fis.read()) != -1) {
            fos.write(data);
        }

        fis.close();
        fos.close();
    }
}
