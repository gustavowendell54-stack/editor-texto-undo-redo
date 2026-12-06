public class DeleteTextCommand implements Command {

    private TextEditor editor;
    private int length;
    private String removedText;

    public DeleteTextCommand(
            TextEditor editor,
            int length) {

        this.editor = editor;
        this.length = length;
    }

    @Override
    public void execute() {

        String content =
                editor.getContent();

        removedText =
                content.substring(
                        content.length() - length);

        editor.delete(length);
    }

    @Override
    public void undo() {
        editor.append(removedText);
    }
}
