public class _1prg_InverseFinder {

    public double findX(double pObjetivo, int dof) {

        double x = 1.0;
        double d = 0.5;
        double error = 0.0000001;

        double pActual = _1prg_Simpson.integrate(x, dof);

        while (Math.abs(pActual - pObjetivo) > error) {

            if (pActual < pObjetivo) {
                x += d;
            } else {
                x -= d;
            }

            double pNuevo = _1prg_Simpson.integrate(x, dof);

            if ((pActual < pObjetivo && pNuevo > pObjetivo) ||
                (pActual > pObjetivo && pNuevo < pObjetivo)) {
                d = d / 2.0;
            }

            pActual = pNuevo;
        }

        return x;
    }
}