public class _1prg_RCalculator {

    private _1prg_DataSet data;

    private double r;     
    private double r2;    
    private double b0;     
    private double b1;     

    public _1prg_RCalculator(_1prg_DataSet data) {
        this.data = data;
    }

    public void calculate() {
        
        int n = data.size();

        double sumX = 0;
        double sumY = 0;
        double sumXY = 0;
        double sumX2 = 0;
        double sumY2 = 0;

        for (int i = 0; i < n; i++) {

            double x = data.getX(i);
            double y = data.getY(i);

            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
            sumY2 += y * y;
        }

        b1 = (n * sumXY - sumX * sumY) /
             (n * sumX2 - sumX * sumX);

        double xAvg = sumX / n;
        double yAvg = sumY / n;

        b0 = yAvg - b1 * xAvg;

        r = (n * sumXY - sumX * sumY) /
            Math.sqrt((n * sumX2 - sumX * sumX) *
                      (n * sumY2 - sumY * sumY));

        r2 = r * r;
    }

    // GETTERS (para acesso CONTROLADO)
    public double getR() {
        return r;
    }

    public double getR2() {
        return r2;
    }

    public double getB0() {
        return b0;
    }

    public double getB1() {
        return b1;
    }

    public double predict(double xk) {
        return b0 + b1 * xk;
    }
}