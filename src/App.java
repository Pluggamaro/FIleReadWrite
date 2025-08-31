import java.io.IO;
import java.io.IOException;
import java.nio.file.Files;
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

        //reading file using a try-with-resources approach using a stream variable
        try(Stream<String> stream = Files.lines(inputPath)){
            
            //streaming over text file conditionally using chain methods

            List<String> processedLines = stream.map(String::trim)// removing trails
                                          .filter(line -> !line.isEmpty())//removing blanks
                                          .map(String::toUpperCase)//convert to uppercase
                                          .collect(Collectors.toList());//collecting results into a list 

            //Writing result to output file
            Files.write(outputPath, processedLines);
            
            System.out.println("Output written succcessfully and stored as 'output.txt'");

        }catch(IOException e){
            System.err.println("Error! " + e.getMessage());
            e.printStackTrace();
        }

}
}
