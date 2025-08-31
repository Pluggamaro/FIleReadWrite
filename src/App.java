
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws IOException {
        
         // Defining the input and output file paths using the modern Path API
        Path inputPath = Paths.get("inputbefore.txt");
        Path outputPath = Paths.get("output.txt");

        //analyzing file to produce a line, word and char count

        try{

        }catch(NoSuchFileException e){

        }catch(IOException e){
            System.out.println("");
        }

}
}
