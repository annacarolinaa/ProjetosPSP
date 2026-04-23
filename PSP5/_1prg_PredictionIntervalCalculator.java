public class _1prg_PredictionIntervalCalculator {

    public double calcularRango(_1prg_DataSet data, _1prg_RCalculator calc) {

        int n = data.size();
        double xk = data.getXk();

        double sumX = 0;
        for (int i = 0; i < n; i++) {
            sumX += data.getX(i);
        }
        double xAvg = sumX / n;

        double sxx = 0;
        for (int i = 0; i < n; i++) {
            double diff = data.getX(i) - xAvg;
            sxx += diff * diff;
        }

        double sumError = 0;
        for (int i = 0; i < n; i++) {
            double xi = data.getX(i);
            double yi = data.getY(i);

            double yPred = calc.getB0() + calc.getB1() * xi;
            sumError += Math.pow(yi - yPred, 2);
        }

        double se = Math.sqrt(sumError / (n - 2));

        double t = getT(n - 2);

        double parte = 1 + (1.0 / n) + Math.pow(xk - xAvg, 2) / sxx;

        return t * se * Math.sqrt(parte);
    }

    // 🔧 CORREÇÃO: evitar loop infinito
    private double getT(int dof) {

        double target = 0.35;
        double x = 1.0;
        double delta = 0.25;

        double p;

        int maxIter = 1000;
        int count = 0;

        while (count < maxIter) {
            count++;

            p = _1prg_Simpson.integrate(x, dof);

            if (Math.abs(p - target) < 1e-8) {
                return x;
            }

            if (p < target) {
                x += delta;
            } else {
                x -= delta;
                delta /= 2;
            }
        }

        // fallback seguro
        return x;
    }

    public double calcularLS(double yk, double ran) {
        return yk + ran;
    }

    public double calcularLI(double yk, double ran) {
        return Math.max(0, yk - ran);
    }
}