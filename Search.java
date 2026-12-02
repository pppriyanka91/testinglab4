import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class Search {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java Search <pattern> <file>");
            System.exit(2);
        }

        String pattern = args[0];
        String fileName = args[1];

        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (IOException | InvalidPathException exception) {
            System.err.println("Cannot read '" + fileName + "': " + exception.getMessage());
            System.exit(1);
        }
    }
}
