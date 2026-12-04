
import java.io.*;

public class Program2 {

    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\Lenovo\\OneDrive\\Desktop\\FileHandling\\Input.txt";
        String path2 = "C:\\Users\\Lenovo\\OneDrive\\Desktop\\FileHandling\\Output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            int data;

            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }

        }

    }
}
