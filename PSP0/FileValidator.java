import java.nio.file.*;
import java.io.*;

public class FileValidator {
    public void validate(String fileName) throws IOException {
        Path path = Paths.get(fileName);

        if (!Files.exists(path)) {
            throw new FileNotFoundException("El archivo no existe.");
        }

        boolean isReadable = Files.isReadable(path);
        boolean isEmpty = (Files.size(path) == 0);

      //  if (!isReadable && isEmpty) {
      //      throw new IOException("Arquivo vazio e somente leitura.");
      //  }
//
      //  if (!isReadable) {
      //      throw new IOException("Não é possível ler o arquivo (somente leitura).");
      //  }

        if (isEmpty) {
            throw new IOException("El archivo está vacío.");
        }
    }
}