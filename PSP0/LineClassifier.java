public class LineClassifier {

    private boolean insideBlockComment = false;

    public LineType classify(String line) {
        String trimmed = line.trim();

        if (trimmed.isEmpty()) {
            return LineType.BLANK;
        }

        if (insideBlockComment) {
            if (trimmed.contains("*/")) {
                insideBlockComment = false;
            }
            return LineType.COMMENT;
        }

        if (trimmed.startsWith("//")) {
            return LineType.COMMENT;
        }

        if (trimmed.startsWith("/*")) {
            if (!trimmed.contains("*/")) {
                insideBlockComment = true;
            }
            return LineType.COMMENT;
        }

        return LineType.CODE;
    }
}