package org.refactoring_kata.text_editor;

import java.util.ArrayList;
import java.util.List;

public class TextEditor {

    private final TextBuffer buffer;
    private final List<Operation> undoStack;
    private final List<Operation> redoStack;

    public TextEditor(TextBuffer buffer) {
        this.buffer = buffer;
        this.undoStack = new ArrayList<>();
        this.redoStack = new ArrayList<>();
    }

    public void insert(int pos, String text) {
        InsertOperation insertOperation = new InsertOperation(buffer, text, pos);
        insertOperation.apply();
        undoStack.add(insertOperation);
        redoStack.clear();
    }

    public void delete(int pos, int textLength) {
        DeleteOperation deleteOperation = new DeleteOperation(buffer, pos, textLength);
        deleteOperation.apply();
        undoStack.add(deleteOperation);
        redoStack.clear();
    }

    public void moveCursor(int position) {
        MoveCursorOperation moveCursorOperation = new MoveCursorOperation(buffer, position);
        moveCursorOperation.apply();
        undoStack.add(moveCursorOperation);
        redoStack.clear();
    }

    public void undo() {
        if (undoStack.isEmpty()) return;
        Operation operation = undoStack.removeLast();
        operation.undo();
        redoStack.add(operation);
    }

    public void redo() {
        if (redoStack.isEmpty()) return;
        Operation operation = redoStack.removeLast();
        operation.apply();
        undoStack.add(operation);
    }

    public String getContent() {
        return buffer.getContent();
    }

    public List<Operation> getUndoStack() {
        return List.copyOf(undoStack);
    }

    public List<Operation> getRedoStack() {
        return List.copyOf(redoStack);
    }
}