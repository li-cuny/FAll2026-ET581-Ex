import java.io.BufferedReader;
import java.io.FileReader;

public class BufferedReaderTest {
    public static void main(String[] args) throws Exception{
        FileReader fileReader = new FileReader("data/data.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        String line = null;
        line = bufferedReader.readLine();
        System.out.println(line);
        System.out.println(bufferedReader.read());
        bufferedReader.close();
        //fileReader.close();
    }
}