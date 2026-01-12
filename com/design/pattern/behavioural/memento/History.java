package com.design.pattern.behavioural.memento;

public class History {
    private TextMemento memento;

    public void save(TextMemento memento) {
        this.memento = memento;
    }

    public TextMemento getMemento() {
        return memento;
    }
}

