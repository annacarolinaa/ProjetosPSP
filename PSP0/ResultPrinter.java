public class ResultPrinter {
    public static void print(String fileName, MetricsCollector metrics) {
        System.out.println("Nombre del archivo: " + fileName);
        System.out.println("--------------------------------------------");
        System.out.println("Cantidad de líneas en blanco: " + metrics.getBlankLines());
        System.out.println("Cantidad de líneas con comentarios: " + metrics.getCommentLines());
        System.out.println("Cantidad de líneas con código: " + metrics.getCodeLines());
        System.out.println("--------------------------------------------");
        System.out.println("Cantidad total de líneas: " + metrics.getTotalLines());
    }
}