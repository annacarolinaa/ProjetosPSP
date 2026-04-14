public class _1prg_ClassInfo {
    private String nombre;
    private int totalLDC;
    private int items;
    private int base;
    private int borradas;
    private int modificadas;
    private int agregadas;
    private String tipo;
    
    public _1prg_ClassInfo(String nombre, int t, int i, int b, int d, int m, int a) {
        this.nombre = nombre;
        this.totalLDC = t;
        this.items = i;
        this.base = b;
        this.borradas = d;
        this.modificadas = m;
        this.agregadas = a;
        this.tipo = clasificar();
    }
    
    private String clasificar() {
        if (base > 0 && (modificadas > 0 || borradas > 0 || agregadas > 0)) {
            return "BASE";
        } else if (base == 0 && modificadas == 0 && borradas == 0 && agregadas > 0) {
            return "NUEVA";
        } else if (base > 0 && modificadas == 0 && borradas == 0 && agregadas == 0) {
            return "REUSADA";
        } else {
            return "ERROR";
        }
    }
    
    public _1prg_ClassInfo combinar(_1prg_ClassInfo otra) {
        int nuevoTotal = this.totalLDC + otra.totalLDC;
        int nuevosItems = this.items + otra.items;
        int nuevaBase = this.base + otra.base;
        int nuevasBorradas = this.borradas + otra.borradas;
        int nuevasModificadas = this.modificadas + otra.modificadas;
        int nuevasAgregadas = nuevoTotal - nuevaBase + nuevasBorradas;
        
        return new _1prg_ClassInfo(
            this.nombre,
            nuevoTotal,
            nuevosItems,
            nuevaBase,
            nuevasBorradas,
            nuevasModificadas,
            nuevasAgregadas
        );
    }
    
    public String getNombre() { return nombre; }
    public int getTotalLDC() { return totalLDC; }
    public int getItems() { return items; }
    public int getBase() { return base; }
    public int getBorradas() { return borradas; }
    public int getModificadas() { return modificadas; }
    public int getAgregadas() { return agregadas; }
    public String getTipo() { return tipo; }
    
    @Override
    public String toString() {
        if (tipo.equals("NUEVA")) {
            return String.format("%s: T=%d, I=%d", nombre, totalLDC, items);
        } else {
            return String.format("%s: T=%d, I=%d, B=%d, D=%d, M=%d, A=%d", 
                nombre, totalLDC, items, base, borradas, modificadas, agregadas);
        }
    }
}