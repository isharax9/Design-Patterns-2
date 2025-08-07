package memento;

import java.util.Stack;
import java.util.EmptyStackException;

// Memento class: Stores the state of the Originator
class TextEditorMemento {
    private final String content;

    public TextEditorMemento(String content) {
        this.content = content;
    }

    public String getSavedContent() {
        return content;
    }
}

// Originator class: The object whose state is to be saved and restored
class TextEditor {
    private String content;

    public TextEditor() {
        this.content = "";
        System.out.println("Text editor initialized with empty content.");
    }

    public void setContent(String newContent) {
        this.content = newContent;
        System.out.println("Current content: \"" + content + "\"");
    }

    public String getContent() {
        return content;
    }

    // Creates a Memento containing a snapshot of the current state
    public TextEditorMemento save() {
        System.out.println("Saving current state...");
        return new TextEditorMemento(content);
    }

    // Restores the Originator's state from a Memento
    public void restore(TextEditorMemento memento) {
        if (memento != null) {
            this.content = memento.getSavedContent();
            System.out.println("Restoring to content: \"" + content + "\"");
        } else {
            System.out.println("No memento to restore from.");
        }
    }
}

// Caretaker class: Manages the Mementos
class History {
    private Stack<TextEditorMemento> historyStack;

    public History() {
        historyStack = new Stack<>();
        System.out.println("History initialized.");
    }

    // Adds a Memento to the history
    public void save(TextEditorMemento memento) {
        historyStack.push(memento);
        System.out.println("State saved to history.");
    }

    // Retrieves the last saved Memento (for undo)
    public TextEditorMemento undo() {
        try {
            System.out.println("Performing undo...");
            return historyStack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Cannot undo, no more states in history.");
            return null; // No memento to return
        }
    }

    public boolean isEmpty() {
        return historyStack.isEmpty();
    }
}

// Main class to demonstrate the Memento pattern
public class MementoPatternDemo {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        System.out.println("\n--- Initial State ---");
        editor.setContent("Hello, ");
        history.save(editor.save()); // Save after "Hello, "

        System.out.println("\n--- First Change ---");
        editor.setContent("Hello, World!");
        history.save(editor.save()); // Save after "Hello, World!"

        System.out.println("\n--- Second Change ---");
        editor.setContent("Hello, Memento Pattern!");
        // No save after this, so it will be lost if we don't save.

        System.out.println("\n--- Undo 1 ---");
        TextEditorMemento memento1 = history.undo();
        if (memento1 != null) {
            editor.restore(memento1);
        }

        System.out.println("\n--- Undo 2 ---");
        TextEditorMemento memento2 = history.undo();
        if (memento2 != null) {
            editor.restore(memento2);
        }

        System.out.println("\n--- Try to Undo Again (No more states) ---");
        TextEditorMemento memento3 = history.undo();
        if (memento3 != null) {
            editor.restore(memento3);
        }
    }
}