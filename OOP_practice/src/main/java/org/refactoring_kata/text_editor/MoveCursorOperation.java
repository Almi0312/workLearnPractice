package org.refactoring_kata.text_editor;

public class MoveCursorOperation implements Operation {

    private final TextBuffer buffer;
    private final int exPosition;
    private final int position;

    public MoveCursorOperation(TextBuffer buffer, int position) {
        this.buffer = buffer;
        this.exPosition = buffer.getCursor();
        this.position = position;
    }

    @Override
    public void apply() {
        buffer.setCursor(position);
    }

    @Override
    public void undo() {
        buffer.setCursor(exPosition);
    }
}
