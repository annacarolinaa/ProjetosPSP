// 🔄 ALTERADO
public class _1prg_RPrinter {

    public void printResults(int n, double xk, _1prg_RCalculator calc,
                         double sig, double ran, double LS, double LI) {

    double yk = calc.predict(xk);

    System.out.println("N = " + n);
    System.out.printf("xk = %.5f\n", xk);
    System.out.printf("r = %.5f\n", calc.getR());
    System.out.printf("r2 = %.5f\n", calc.getR2());
    System.out.printf("b0 = %.5f\n", calc.getB0());
    System.out.printf("b1 = %.5f\n", calc.getB1());
    System.out.printf("yk = %.5f\n", yk);
    System.out.printf("sig = %.10f\n", sig);
    System.out.printf("ran = %.5f\n", ran);
    System.out.printf("LS = %.5f\n", LS);
    System.out.printf("LI = %.5f\n", LI);
}

}