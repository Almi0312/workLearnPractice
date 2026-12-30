package org.refactoring_kata.text_editor;

public interface Operation {
    void apply();

    void undo();
}
