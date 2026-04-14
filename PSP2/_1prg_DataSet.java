import java.util.*;

public class _1prg_DataSet {

    private double xk;
    private List<Double> xValues = new ArrayList<>();
    private List<Double> yValues = new ArrayList<>();

    public void setXk(double xk) {
        this.xk = xk;
    }

    public double getXk() {
        return xk;
    }

    public void add(double x, double y) {
        xValues.add(x);
        yValues.add(y);
    }

    public int size() {
        return xValues.size();
    }

    public double getX(int i) {
        return xValues.get(i);
    }

    public double getY(int i) {
        return yValues.get(i);
    }
}