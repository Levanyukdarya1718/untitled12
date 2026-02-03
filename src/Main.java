import java.nio.file.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args)throws IOException {
        Path filePath = Paths.get("simple.txt");
        List<String>data = Arrays.asList("Зачем выходить оттуда, куда вернешься вечером");
        Files.write(filePath, data, StandardOpenOption.CREATE);


        Path filePath2 = Paths.get("log.txt");
        List<String>list = Arrays.asList("таким же, каким ты был, тем более — изувеченным?");
        Files.write(filePath,list,StandardOpenOption.APPEND,StandardOpenOption.CREATE);
    }
}