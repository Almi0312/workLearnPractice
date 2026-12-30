package org.refactoring_kata.text_editor;

public class DeleteOperation implements Operation {

    private final TextBuffer buffer;
    private final int position;
    private String valueByDelete;
    private final int textLength;

    public DeleteOperation(TextBuffer buffer, int position, int textLength) {
        this.buffer = buffer;
        this.position = position;
        this.textLength = textLength;
    }

    @Override
    public void apply() {
        this.valueByDelete = buffer.textAt(position, position + textLength);
        buffer.delete(position, textLength);
    }

    @Override
    public void undo() {
        buffer.insert(position, valueByDelete);
    }
}
