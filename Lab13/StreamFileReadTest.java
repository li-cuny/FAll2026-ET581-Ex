import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Stream;
public class StreamFileReadTest {
    public static void main(String[] args) {
        try{
            Path inputPath = Path.of("data/data1.csv");
            Stream<String> lines = Files.lines(inputPath);
            //lines.forEach(System.out::println);
            lines.map(line-> line.split(",")) // 1,apple,2.5,9 => [1,apple,2.5, 9]
                //.forEach(arr -> new Product(arr[0],arr[1],arr[2],arr[3]))
                .forEach(arr -> System.out.println(Arrays.toString(arr)));
        }catch (IOException ex){
            System.out.println(ex.getMessage());
        }
    }
}