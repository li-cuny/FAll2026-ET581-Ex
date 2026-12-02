import java.io.FileReader;
import java.io.FileWriter;

public class FileReaderTest {
    public static void main(String[] args) throws Exception {
        FileReader fileReader = new FileReader("data/data.txt");
        String line = null;
        int i;
        i = fileReader.read();
        System.out.println((char)i);
        i = fileReader.read();
        System.out.println((char)i);
        i = fileReader.read();
        System.out.println((char)i);

        FileWriter fileWriter = new FileWriter("out.txt");
        fileWriter.write(84);
        fileWriter.write(85);
        fileWriter.flush();

        fileReader.close();
        fileWriter.close();
    }
}