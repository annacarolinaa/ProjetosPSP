import java.util.List;

public class MetricsProcessor {

    private MetricsCollector metrics = new MetricsCollector();

    public void process(String fileName) throws Exception {
        FileReaderUtil reader = new FileReaderUtil();
        LineClassifier classifier = new LineClassifier();

        List<String> lines = reader.readLines(fileName);
        for (String line : lines) {
            LineType type = classifier.classify(line);
            metrics.add(type);
        }
    }

    public MetricsCollector getMetrics() {
        return metrics;
    }
}