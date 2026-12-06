public class TextEditor {

    private String content = "";

    public void append(String text) {
        content += text;
    }

    public void delete(int length) {
        content = content.substring(
                0,
                content.length() - length);
    }

    public String getContent() {
        return content;
    }
}
