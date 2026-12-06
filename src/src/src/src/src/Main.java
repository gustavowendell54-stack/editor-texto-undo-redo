public class Main {

    public static void main(String[] args) {

        TextEditor editor =
                new TextEditor();

        CommandManager manager =
                new CommandManager();

        manager.executeCommand(
                new AddTextCommand(
                        editor,
                        "Olá "
                ));

        manager.executeCommand(
                new AddTextCommand(
                        editor,
                        "Mundo"
                ));

        System.out.println(
                editor.getContent());

        manager.undo();

        System.out.println(
                editor.getContent());

        manager.redo();

        System.out.println(
                editor.getContent());
    }
}
