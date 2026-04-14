import java.util.*;

public class _1prg_Main {

    public static void main(String[] args) {

        Scanner scanner = null;  // <-- Declarar fuera del try
        
        try {
            scanner = new Scanner(System.in);

            System.out.print("Ingrese el nombre del archivo: ");
            String filename = scanner.nextLine();

            _1prg_FileReader reader = new _1prg_FileReader();
            _1prg_DataSet data = reader.readFile(filename);

            if (data == null) {
                System.out.println("Error: no se pudo leer el archivo.");
                return;
            }

            if (data.size() < 2) {
                System.out.println("Error: se necesitan al menos 2 pares de datos.");
                return;
            }

            _1prg_RCalculator calc = new _1prg_RCalculator(data);
            calc.calculate();

            _1prg_RPrinter printer = new _1prg_RPrinter();
            printer.printResults(data.size(), data.getXk(), calc);
            
        } finally {
            if (scanner != null) {
                scanner.close();
                System.out.println("Scanner cerrado."); 
            }
        }
    }
}