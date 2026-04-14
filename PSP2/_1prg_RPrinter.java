public class _1prg_RPrinter {

    public void printResults(int n, double xk, _1prg_RCalculator calc) {

        double yk = calc.predict(xk);

        System.out.println("\n══════════════════════════════════");
        System.out.println("    RESULTADOS DE REGRESIÓN      ");
        System.out.println("══════════════════════════════════");
        System.out.printf("N  = %-27d \n", n);
        System.out.printf("xk = %-27.1f \n", xk);
        System.out.printf("r  = %-27.5f \n", calc.getR());
        System.out.printf("r² = %-27.5f \n", calc.getR2());
        System.out.printf("Beta0 = %-27.5f \n", calc.getB0());
        System.out.printf("Beta1 = %-27.5f \n", calc.getB1());
        System.out.printf("yk = %-27.5f \n", yk);
        System.out.println("══════════════════════════════════");

        System.out.print("\n ");
        if (calc.getR2() >= 0.9) {
            System.out.println("¡Increíble! Predicción excelente ");
        } else if (calc.getR2() >= 0.7) {
            System.out.println("¡Muy bien! Relación fuerte ");
        } else if (calc.getR2() >= 0.5) {
            System.out.println("Aceptable, pero con precaución ");
        } else {
            System.out.println("No confiable para predicciones ");
        }

    }
}