public class _1prg_SignificanceCalculator {

    public double calculate(double r, int n) {

        if (Math.abs(r) >= 1.0) {
            return 0.0;
        }

        double denominator = Math.sqrt(1 - r * r);

        if (denominator == 0.0) {
            return 0.0;
        }

        double x = (Math.abs(r) * Math.sqrt(n - 2)) / denominator;

        double p = _1prg_Simpson.integrate(x, n - 2);

        double sig = 1 - 2 * p;

        if (Double.isNaN(sig) || Double.isInfinite(sig)) {
            return 0.0;
        }

        return sig;
    }
}