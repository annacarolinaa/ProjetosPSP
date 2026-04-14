public class _1prg_TDistribution {

    private final double constante;
    private final int dof;

    public _1prg_TDistribution(int dof) {
        this.dof = dof;
        double numerador = _1prg_Gamma.gamma((dof + 1) / 2.0);
        double denominador = Math.sqrt(dof * Math.PI) * _1prg_Gamma.gamma(dof / 2.0);
        this.constante = numerador / denominador;
    }

    public double evaluate(double t) {
        double termino = 1.0 + (t * t) / dof;
        double exponente = -(dof + 1.0) / 2.0;
        return constante * Math.pow(termino, exponente);
    }
}