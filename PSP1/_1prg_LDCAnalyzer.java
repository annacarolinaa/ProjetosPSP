import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class _1prg_FileProcessor {
    private _1prg_LDCAnalyzer analyzer;
    
    public _1prg_FileProcessor() {
        this.analyzer = new _1prg_LDCAnalyzer();
    }
    
    public _1prg_ClassInfo procesar(String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        }
        
        String nombreClase = new java.io.File(ruta).getName();
        int idxPunto = nombreClase.lastIndexOf('.');
        if (idxPunto > 0) {
            nombreClase = nombreClase.substring(0, idxPunto);
        }
        
        return analyzer.analizar(nombreClase, lineas);
    }
}