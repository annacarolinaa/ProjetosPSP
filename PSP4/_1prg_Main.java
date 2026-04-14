import java.util.Scanner;

public class _1prg_Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double p = leerDouble("Ingrese el valor de p: ");
        int dof = leerInt("Ingrese los grados de libertad: ");

        _1prg_InverseFinder finder = new _1prg_InverseFinder();
        double x = finder.findX(p, dof);

        _1prg_RCalculator calc = new _1prg_RCalculator(x, dof);
        calc.calculate();

        _1prg_RPrinter printer = new _1prg_RPrinter();
        printer.printResults(p, dof, x);

        scanner.close();
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine();

            try {
                double value = Double.parseDouble(input);
                if (value >= 0 && value <= 0.5) {
                    return value;
                } else {
                    System.out.println("Error: p debe estar entre 0 y 0.5");
                }
            } catch (Exception e) {
                System.out.println("Error: formato numérico inválido");
            }
        }
    }

    private static int leerInt(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine();

            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Error: dof debe ser mayor a cero");
                }
            } catch (Exception e) {
                System.out.println("Error: formato numérico inválido");
            }
        }
    }
}