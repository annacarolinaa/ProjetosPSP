public class _1prg_Simpson {

    private static final double E = 1e-7;
    private static final int SEGMENTOS_INICIALES = 4;
    private static final int MAX_SEGMENTOS = 1048576;

    public static double integrate(double x, int dof) {
        _1prg_TDistribution tdist = new _1prg_TDistribution(dof);
        int n = SEGMENTOS_INICIALES;
        double p_anterior = 0.0;
        double p_actual = simpson(x, dof, n, tdist);
        
        while (Math.abs(p_actual - p_anterior) > E && n <= MAX_SEGMENTOS) {
            p_anterior = p_actual;
            n *= 2;
            p_actual = simpson(x, dof, n, tdist);
        }
        
        return p_actual;
    }

    private static double simpson(double x, int dof, int n, _1prg_TDistribution tdist) {
        double W = x / n;
        double suma = tdist.evaluate(0.0) + tdist.evaluate(x);
        
        for (int i = 1; i <= n - 1; i += 2) {
            suma += 4.0 * tdist.evaluate(i * W);
        }
        
        for (int i = 2; i <= n - 2; i += 2) {
            suma += 2.0 * tdist.evaluate(i * W);
        }
        
        return (W / 3.0) * suma;
    }
}