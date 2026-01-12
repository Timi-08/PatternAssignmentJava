package com.design.pattern.behavioural.memento;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.setText("Hello");
        history.save(editor.save());

        editor.setText("Hello World");
        editor.restore(history.getMemento());
    }
}

