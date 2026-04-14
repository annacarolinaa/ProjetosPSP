import java.io.*;

public class _1prg_FileReader {

    public _1prg_DataSet readFile(String filename) {

        _1prg_DataSet data = new _1prg_DataSet();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) {
                System.out.println("Error: archivo vacío.");
                return null;
            }
            
            double xk = Double.parseDouble(firstLine.trim());
            if (xk < 0) {
                System.out.println("Error: xk no puede ser negativo: " + xk);
                return null;
            }
            data.setXk(xk);
            
            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                
                if (line.trim().isEmpty())
                    continue;
                
                String[] parts = line.split(",");
                
                if (parts.length < 2) {
                    System.out.println("Advertencia: línea " + lineNumber + " ignorada (formato incorrecto)");
                    continue;
                }
                
                double x = Double.parseDouble(parts[0].trim());
                double y = Double.parseDouble(parts[1].trim());
                
                // ADVERTÊNCIA PARA VALORES NEGATIVOS
                if (x < 0 || y < 0) {
                    System.out.println("Advertencia: valores negativos ignorados en línea " + lineNumber + 
                                     ": (" + x + ", " + y + ")");
                    continue;  
                }
                
                data.add(x, y);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: archivo '" + filename + "' no encontrado.");
            return null;
        } catch (NumberFormatException e) {
            System.out.println("Error: formato numérico inválido en el archivo.");
            return null;
        } catch (Exception e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
            return null;
        }

        return data;
    }
}