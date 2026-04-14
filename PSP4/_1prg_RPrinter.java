import java.math.BigDecimal;
import java.math.RoundingMode;

public class _1prg_RPrinter {

    public void printResults(double p, int dof, double x) {

        System.out.println("\n══════════════════════════════════");
        System.out.println("    DISTRIBUCIÓN t DE STUDENT");
        System.out.println("══════════════════════════════════");

        System.out.println("p   = " + formatDecimal(p));
        System.out.println("dof = " + dof);
        System.out.println("x   = " + formatDecimal(x));

        System.out.println("══════════════════════════════════");
    }

    private String formatDecimal(double value) {

        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(5, RoundingMode.HALF_UP);

        return bd.toString();
    }
}