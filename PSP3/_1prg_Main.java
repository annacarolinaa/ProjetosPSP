import java.util.Scanner;

public class _1prg_Main {

    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        try {
            double x = leerDouble("Ingrese el valor de x: ");
            int dof = leerInt("Ingrese los grados de libertad: ");
            
            _1prg_RCalculator calc = new _1prg_RCalculator(x, dof);
            calc.calculate();
            
            _1prg_RPrinter printer = new _1prg_RPrinter();
            printer.printResults(x, dof, calc.getP());
            
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) continue;
            
            try {
                double valor = Double.parseDouble(entrada);
                if (valor >= 0) return valor;
                System.out.println("Error: x debe ser mayor o igual a cero");
            } catch (NumberFormatException e) {
                System.out.println("Error: formato numérico inválido");
            }
        }
    }

    private static int leerInt(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) continue;
            
            try {
                int valor = Integer.parseInt(entrada);
                if (valor > 0) return valor;
                System.out.println("Error: dof debe ser mayor a cero");
            } catch (NumberFormatException e) {
                System.out.println("Error: formato numérico inválido");
            }
        }
    }
}