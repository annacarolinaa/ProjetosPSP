public class _1prg_Gamma {

    private static final double PI = 3.141592653589793;

    public static double gamma(double z) {
        if (Math.abs(z - 1.0) < 1e-12) return 1.0;
        if (Math.abs(z - 0.5) < 1e-12) return Math.sqrt(PI);
        
        if (z > 1.0) return (z - 1.0) * gamma(z - 1.0);
        return gamma(z + 1.0) / z;
    }
}