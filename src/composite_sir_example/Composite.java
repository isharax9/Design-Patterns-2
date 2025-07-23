package composite_sir_example;

import java.util.ArrayList;
import java.util.List;

// File Class
class File {
    private String name;

    public File(String name) {
        this.name = name;
    }

    public void open() {
        System.out.println("Opening file: " + name);
    }
}

// Folder Class
class Folder {
    private String folderName;
    private List<File> files = new ArrayList<>();
    private List<Folder> subFolders = new ArrayList<>();

    public Folder(String folderName) {
        this.folderName = folderName;
    }

    public void addFile(File file) {
        files.add(file);
    }

    public void addFolder(Folder folder) {
        subFolders.add(folder);
    }

    public void openAll() {
        System.out.println("Opening folder: " + folderName);
        for (File file : files) {
            file.open(); // Call open() on each file
        }
        for (Folder subFolder : subFolders) {
            subFolder.openAll(); // Recursively call openAll() on subfolders
        }
    }
}

// Composite Class with main method
public class Composite {
    public static void main(String[] args) {
        // Create files
        File file1 = new File("Resume.pdf");
        File file2 = new File("Budget.xlsx");
        File file3 = new File("Photo.jpg");

        // Create folders and add files
        Folder folder1 = new Folder("Documents");
        folder1.addFile(file1);
        folder1.addFile(file2);

        Folder folder2 = new Folder("Images");
        folder2.addFile(file3);

        // Create a root folder and add subfolders
        Folder root = new Folder("root");
        root.addFolder(folder1);
        root.addFolder(folder2);

        // Open all files and subfolders from the root
        root.openAll();
    }
}