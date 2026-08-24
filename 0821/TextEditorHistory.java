import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditorHistory {

    private Deque<String> undoStack = new ArrayDeque<>();
    private Deque<String> redoStack = new ArrayDeque<>();

    private String currentText = "";

    // 新增編輯操作
    public void edit(String newText) {

        // 將目前狀態保存到 undo
        undoStack.push(currentText);

        // 更新文字
        currentText = newText;

        // 新操作發生後，redo 必須清空
        redoStack.clear();

        System.out.println("Edit: " + newText);
        printState();
    }

    // Undo
    public void undo() {

        if (undoStack.isEmpty()) {
            System.out.println("Undo Stack 為空，無法 Undo");
            printState();
            return;
        }

        // 目前狀態移到 redo
        redoStack.push(currentText);

        // 從 undo 取回上一個狀態
        currentText = undoStack.pop();

        System.out.println("Undo");
        printState();
    }

    // Redo
    public void redo() {

        if (redoStack.isEmpty()) {
            System.out.println("Redo Stack 為空，無法 Redo");
            printState();
            return;
        }

        // 目前狀態移回 undo
        undoStack.push(currentText);

        // 取回 redo 狀態
        currentText = redoStack.pop();

        System.out.println("Redo");
        printState();
    }

    // 顯示目前狀態
    public void printState() {
        System.out.println("Current Text: \"" + currentText + "\"");
        System.out.println("Undo Stack: " + undoStack);
        System.out.println("Redo Stack: " + redoStack);
        System.out.println();
    }

    public static void main(String[] args) {

        TextEditorHistory editor = new TextEditorHistory();

        System.out.println("===== 初始狀態 =====");
        editor.printState();

        // 新增操作
        editor.edit("Hello");
        editor.edit("Hello World");
        editor.edit("Hello World!");

        // Undo
        editor.undo();

        // 再 Undo
        editor.undo();

        // Redo
        editor.redo();

        // 新增操作後 redo 應該被清空
        editor.edit("Hello Java");

        // 此時 redo 應該失敗
        editor.redo();

        // 測試連續 Undo
        editor.undo();
        editor.undo();
        editor.undo();

        // 空 Undo Stack 測試
        editor.undo();
    }
}