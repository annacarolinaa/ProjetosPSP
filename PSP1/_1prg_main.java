import java.util.List;

public class _1prg_LDCAnalyzer {
    private boolean dentroComentario;
    
    public _1prg_LDCAnalyzer() {
        this.dentroComentario = false;
    }
    
    public _1prg_ClassInfo analizar(String nombreClase, List<String> lineas) {
        int total = 0;
        int items = 0;
        int base = 0;
        int borradas = 0;
        int modificadas = 0;
        
        for (String linea : lineas) {
            linea = linea.trim();
            
            if (linea.isEmpty()) continue;
            
            // Manejo de comentarios de bloque
            if (linea.contains("/*")) {
                if (!linea.contains("*/")) {
                    dentroComentario = true;
                    continue;
                } else {
                    int inicio = linea.indexOf("/*");
                    int fin = linea.indexOf("*/") + 2;
                    String antes = linea.substring(0, inicio).trim();
                    String despues = linea.substring(fin).trim();
                    linea = (antes + " " + despues).trim();
                }
            }
            
            if (dentroComentario) {
                if (linea.contains("*/")) {
                    dentroComentario = false;
                    int fin = linea.indexOf("*/") + 2;
                    linea = linea.substring(fin).trim();
                } else {
                    continue;
                }
            }
            
            boolean esSoloEtiqueta = false;
            
            if (linea.contains("//.i")) {
                items++;
                if (linea.replace("//.i", "").trim().isEmpty()) {
                    esSoloEtiqueta = true;
                }
            }
            
            if (linea.contains("//.m")) {
                modificadas++;
            }
            
            int idxB = linea.indexOf("//.b=");
            if (idxB >= 0) {
                String valor = linea.substring(idxB + 5).split("\\s")[0];
                try {
                    base += Integer.parseInt(valor);
                } catch (NumberFormatException e) {
                    System.out.println("  [!] Valor inválido en //.b");
                }
                if (linea.substring(0, idxB).trim().isEmpty()) {
                    esSoloEtiqueta = true;
                    continue;
                }
            }
            
            int idxD = linea.indexOf("//.d=");
            if (idxD >= 0) {
                String valor = linea.substring(idxD + 5).split("\\s")[0];
                try {
                    borradas += Integer.parseInt(valor);
                } catch (NumberFormatException e) {
                    System.out.println("  [!] Valor inválido en //.d");
                }
                if (linea.substring(0, idxD).trim().isEmpty()) {
                    esSoloEtiqueta = true;
                    continue;
                }
            }
            
            if (esSoloEtiqueta) continue;
            
            int idxComent = linea.indexOf("//");
            if (idxComent >= 0) {
                String resto = linea.substring(idxComent);
                if (!resto.startsWith("//.i") && !resto.startsWith("//.m") && 
                    !resto.startsWith("//.b=") && !resto.startsWith("//.d=")) {
                    linea = linea.substring(0, idxComent).trim();
                }
            }
            
            if (esLineaCodigo(linea)) {
                total++;
            }
        }
        
        int agregadas = total - base + borradas;
        
        if (items == 0) {
            System.out.println("\n  ⚠️ ATENCIÓN: Archivo '" + nombreClase + "' no tiene ningún //.i!");
            System.out.println("     El estándar exige que toda parte tenga al menos 1 item.\n");
        }
        
        return new _1prg_ClassInfo(nombreClase, total, items, base, borradas, modificadas, agregadas);
    }
    
    private boolean esLineaCodigo(String linea) {
        if (linea == null || linea.isEmpty()) return false;
        if (linea.startsWith("//")) return false;
        if (linea.equals("{") || linea.equals("}") || linea.equals(";")) return false;
        if (linea.matches("^\\s*$")) return false;
        return true;
    }
}