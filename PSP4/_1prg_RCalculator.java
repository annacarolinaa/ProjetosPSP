public class _1prg_RCalculator {

    private final double x;
    private final int dof;
    private double p;

    public _1prg_RCalculator(double x, int dof) {
        this.x = x;
        this.dof = dof;
    }

    public void calculate() {
        this.p = _1prg_Simpson.integrate(this.x, this.dof);
    }

    public double getP() { return p; }
    public double getX() { return x; }
    public int getDof() { return dof; }
}