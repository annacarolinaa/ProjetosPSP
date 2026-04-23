import java.util.Scanner;

public class _1prg_Main {

    public static void main(String[] args) {

        // entrada do usuário
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del archivo: ");
        String archivo = scanner.nextLine();

        // leitura do arquivo
        _1prg_FileReader reader = new _1prg_FileReader();
        _1prg_DataSet data = reader.readFile(archivo);

        // validação
        if (data == null || data.size() < 2) {
            System.out.println("Error: datos insuficientes o archivo inválido.");
            return;
        }

        // cálculo de regresión
        _1prg_RCalculator calc = new _1prg_RCalculator(data);
        calc.calculate();

        int n = data.size();

        // predicción
        double yk = calc.predict(data.getXk());

        // significancia
        _1prg_SignificanceCalculator sigCalc = new _1prg_SignificanceCalculator();
        double sig = sigCalc.calculate(calc.getR(), n);

        // intervalo de predicción
        _1prg_PredictionIntervalCalculator pred = new _1prg_PredictionIntervalCalculator();
        double ran = pred.calcularRango(data, calc);

        double LS = pred.calcularLS(yk, ran);
        double LI = pred.calcularLI(yk, ran);

        // impresión
        _1prg_RPrinter printer = new _1prg_RPrinter();
        printer.printResults(n, data.getXk(), calc, sig, ran, LS, LI);

        scanner.close();
    }
}