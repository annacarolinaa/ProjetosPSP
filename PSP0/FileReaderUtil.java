import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileReaderUtil {
    public List<String> readLines(String fileName) throws IOException {
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }
        
        return lines;
    }
}