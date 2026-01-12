package com.design.pattern.behavioural.memento;

public class TextEditor {
    private String text;

    public void setText(String text) {
        this.text = text;
        System.out.println("Current Text: " + text);
    }

    public TextMemento save() {
        return new TextMemento(text);
    }

    public void restore(TextMemento memento) {
        text = memento.getText();
        System.out.println("Restored Text: " + text);
    }
}

