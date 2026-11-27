import java.util.*;

abstract class FileSystemItem {
    protected String name;
    protected Folder parent;
    FileSystemItem(String name) { this.name = name; }
    String getPath() { return (parent == null ? "" : parent.getPath()) + "/" + name; }
    abstract void print(String indent);
}
class FileItem extends FileSystemItem {
    private final int size;
    FileItem(String name, int size) { super(name); this.size = size; }
    void print(String indent) { System.out.println(indent + "File: " + name + " (" + size + "KB)"); }
}
class Shortcut extends FileSystemItem {
    private final FileSystemItem target;
    Shortcut(String name, FileSystemItem target) { super(name); this.target = target; }
    void print(String indent) { System.out.println(indent + "Shortcut: " + name + " -> " + target.getPath()); }
}
class Folder extends FileSystemItem {
    private final List<FileSystemItem> children = new ArrayList<>();
    Folder(String name) { super(name); }
    Folder add(FileSystemItem item) { item.parent = this; children.add(item); return this; }
    void print(String indent) {
        System.out.println(indent + "Folder: " + name);
        for (FileSystemItem c : children) c.print(indent + "  ");
    }
}

public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("docs");
        FileItem a = new FileItem("a.txt", 12);
        docs.add(a).add(new FileItem("b.txt", 8)).add(new Shortcut("a-shortcut", a));
        root.add(docs).add(new FileItem("readme.md", 4));
        root.print("");
    }
}
