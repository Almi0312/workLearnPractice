package org.refactoring_kata.text_editor;

public class InsertOperation implements Operation {

    private final TextBuffer buffer;
    private final String text;
    private final int position;

    public InsertOperation(TextBuffer buffer, String text, int position) {
        this.buffer = buffer;
        this.text = text;
        this.position = position;
    }

    @Override
    public void apply() {
        buffer.insert(position, text);
        buffer.setCursor(position + text.length());
    }

    @Override
    public void undo() {
        buffer.delete(position, text.length());
        buffer.setCursor(position);
    }
}
