package org.refactoring_kata.text_editor;

public class TextBuffer {
    private final StringBuilder content;
    private int cursor;

    public TextBuffer(StringBuilder content, int cursor) {
        this.content = new StringBuilder(content);
        this.cursor = cursor;
    }

    void insert(int pos, String text) {
        content.insert(pos, text);
    }

    void delete(int pos, int len) {
        content.delete(pos, pos + len);
    }

    String textAt(int pos, int len) {
        return content.substring(pos, pos + len);
    }

    void setCursor(int pos) {
        cursor = pos;
    }

    int getCursor() {
        return cursor;
    }

    String getContent() {
        return content.toString();
    }
}
