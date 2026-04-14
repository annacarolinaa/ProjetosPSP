import java.util.Scanner;
import java.io.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Ingrese el nombre del archivo: ");
            String fileName = scanner.nextLine();

            FileValidator validator = new FileValidator();
            validator.validate(fileName);

            MetricsProcessor processor = new MetricsProcessor();
            processor.process(fileName);

            MetricsCollector metrics = processor.getMetrics();
            ResultPrinter.print(fileName, metrics);

        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}