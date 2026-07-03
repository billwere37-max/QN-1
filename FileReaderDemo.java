import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {

    // try-with-resources: BufferedReader auto-closes even if an exception
    // happens partway through reading, so the file handle never leaks
    public static void readFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        // no finally/close() needed here, the resource closes itself
    }

    public static void main(String[] args) {
        readFile("sample.txt");
    }
}
