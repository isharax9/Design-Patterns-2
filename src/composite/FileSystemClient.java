package composite;

import java.util.ArrayList;
import java.util.List;

// Component Interface
interface FileSystemComponent {
    String getName();
    int getSize(); // Returns size in bytes
    void showContents(int indentLevel); // Shows contents (like listing files/folders)
    void delete(); // Simulates deleting the component
}

// Leaf
class File implements FileSystemComponent {
    private String name;
    private int size; // Size in bytes

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void showContents(int indentLevel) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < indentLevel; i++) {
            indent.append("  "); // Two spaces per indent level
        }
        System.out.println(indent.toString() + "- File: " + name + " (" + size + " bytes)");
    }

    @Override
    public void delete() {
        System.out.println("Deleting file: " + name);
        // In a real system, actual file deletion logic would go here
    }
}

// Composite
class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children;

    public Folder(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void addComponent(FileSystemComponent component) {
        children.add(component);
    }

    public void removeComponent(FileSystemComponent component) {
        children.remove(component);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : children) {
            totalSize += component.getSize(); // Recursively get size of children
        }
        return totalSize;
    }

    @Override
    public void showContents(int indentLevel) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < indentLevel; i++) {
            indent.append("  ");
        }
        System.out.println(indent.toString() + "+ Folder: " + name + "/");
        for (FileSystemComponent component : children) {
            component.showContents(indentLevel + 1); // Recursively show contents of children
        }
    }

    @Override
    public void delete() {
        System.out.println("Deleting folder: " + name + "/");
        // Create a copy to avoid ConcurrentModificationException if children remove themselves from the parent
        List<FileSystemComponent> childrenCopy = new ArrayList<>(children);
        for (FileSystemComponent component : childrenCopy) {
            component.delete(); // Recursively delete children
        }
        // Clear the list of children after they are "deleted"
        children.clear();
        // In a real system, actual folder deletion logic (after children are deleted) would go here
    }
}

// Client Code Example (main class)
public class FileSystemClient {
    public static void main(String[] args) {
        // Create files
        File resumePdf = new File("Resume.pdf", 500);
        File imageJpg = new File("photo.jpg", 1024);
        File reportDocx = new File("MonthlyReport.docx", 2048);
        File configTxt = new File("config.txt", 100);

        // Create folders
        Folder root = new Folder("C:");
        Folder documents = new Folder("Documents");
        Folder pictures = new Folder("Pictures");
        Folder projects = new Folder("Projects");
        Folder projectAlpha = new Folder("ProjectAlpha");

        // Build the file system hierarchy
        root.addComponent(documents);
        root.addComponent(pictures);
        root.addComponent(projects);

        documents.addComponent(resumePdf);
        documents.addComponent(reportDocx);

        pictures.addComponent(imageJpg);

        projects.addComponent(projectAlpha);
        projects.addComponent(configTxt); // A file directly in Projects

        projectAlpha.addComponent(new File("code.java", 3000));
        projectAlpha.addComponent(new File("tests.xml", 500));
        projectAlpha.addComponent(new File("README.md", 200));

        System.out.println("--- Showing all contents of the file system ---");
        root.showContents(0);

        System.out.println("\n--- Calculating total size of 'Documents' folder ---");
        System.out.println("Total size of 'Documents': " + documents.getSize() + " bytes");

        System.out.println("\n--- Calculating total size of 'Projects' folder ---");
        System.out.println("Total size of 'Projects': " + projects.getSize() + " bytes");

        System.out.println("\n--- Calculating total size of 'C:' (root) folder ---");
        System.out.println("Total size of 'C:': " + root.getSize() + " bytes");

        System.out.println("\n--- Deleting 'ProjectAlpha' folder ---");
        // Before deleting, let's remove it from its parent for accurate later display
        projects.removeComponent(projectAlpha); // Important for visual consistency after deletion
        projectAlpha.delete();


        System.out.println("\n--- Showing contents of 'Projects' after deletion ---");
        projects.showContents(0); // Now ProjectAlpha won't be listed

        System.out.println("\n--- Attempting to delete the entire 'C:' drive ---");
        root.delete();
    }
}