public class _1prg_RCalculator {

    private _1prg_DataSet data;

    private double r, r2, b0, b1;

    public _1prg_RCalculator(_1prg_DataSet data) {
        this.data = data;
    }

    public void calculate() {

        int n = data.size();

        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0, sumY2 = 0;

        for (int i = 0; i < n; i++) {
            double x = data.getX(i);
            double y = data.getY(i);

            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
            sumY2 += y * y;
        }

        // 🔧 CORREÇÃO: evitar divisão por zero
        double denom = (n * sumX2 - sumX * sumX);

        if (denom == 0) {
            b1 = 0;
        } else {
            b1 = (n * sumXY - sumX * sumY) / denom;
        }

        double xAvg = sumX / n;
        double yAvg = sumY / n;

        b0 = yAvg - b1 * xAvg;

        double denomR = Math.sqrt(
            (n * sumX2 - sumX * sumX) *
            (n * sumY2 - sumY * sumY)
        );

        // 🔧 CORREÇÃO: evitar NaN em r
        if (denomR == 0) {
            r = 0;
        } else {
            r = (n * sumXY - sumX * sumY) / denomR;
        }

        r2 = r * r;
    }

    public double predict(double xk) {
        return b0 + b1 * xk;
    }

    public double getR() { return r; }
    public double getR2() { return r2; }
    public double getB0() { return b0; }
    public double getB1() { return b1; }
}