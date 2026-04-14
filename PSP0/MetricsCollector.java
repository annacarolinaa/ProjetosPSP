public class MetricsCollector {
    private int blankLines = 0;
    private int commentLines = 0;
    private int codeLines = 0;

    public void add(LineType type) {
        switch (type) {
            case BLANK:
                blankLines++;
                break;
            case COMMENT:
                commentLines++;
                break;
            case CODE:
                codeLines++;
                break;
        }
    }

    public int getBlankLines() { return blankLines; }
    public int getCommentLines() { return commentLines; }
    public int getCodeLines() { return codeLines; }
    public int getTotalLines() { return blankLines + commentLines + codeLines; }
}