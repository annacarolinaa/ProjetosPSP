import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class _1prg_main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> archivos = new ArrayList<>();
        
        System.out.println("=== Contador LDC ===");
        System.out.println("Digite el nombre de los archivos (ENTER vacío para terminar):");
        
        while (true) {
            System.out.print("> ");
            String nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) break;
            archivos.add(nombre);
        }
        
        if (archivos.isEmpty()) {
            System.out.println("Ningún archivo informado. Cerrando...");
            scanner.close();
            return;
        }
        
        _1prg_FileProcessor processor = new _1prg_FileProcessor();
        Map<String, _1prg_ClassInfo> mapaClases = new HashMap<>();
        int totalGeneral = 0;
        
        for (String nombreArchivo : archivos) {
            File archivo = new File(nombreArchivo);
            if (!archivo.exists()) {
                System.out.println("Archivo no encontrado: " + nombreArchivo);
                continue;
            }
            
            try {
                System.out.println("\nProcesando: " + nombreArchivo);
                _1prg_ClassInfo ci = processor.procesar(nombreArchivo);
                
                String nombreBase = ci.getNombre();
                
                if (mapaClases.containsKey(nombreBase)) {
                    System.out.println("  -> Combinando con parte existente: " + nombreBase);
                    _1prg_ClassInfo existente = mapaClases.get(nombreBase);
                    _1prg_ClassInfo combinada = existente.combinar(ci);
                    mapaClases.put(nombreBase, combinada);
                } else {
                    mapaClases.put(nombreBase, ci);
                }
                
                System.out.println("  -> OK! LDC: " + ci.getTotalLDC());
            } catch (Exception e) {
                System.out.println("  -> ERROR: " + e.getMessage());
            }
        }
        
        List<_1prg_ClassInfo> clases = new ArrayList<>();
        for (_1prg_ClassInfo ci : mapaClases.values()) {
            clases.add(ci);
            totalGeneral += ci.getTotalLDC();
        }
        
        _1prg_ReportGenerator.gerar(clases, totalGeneral);
        scanner.close();
    }
}