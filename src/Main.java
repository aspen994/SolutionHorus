import java.util.List;

class SimpleFolder implements Folder {
    private String name, size;
    public SimpleFolder(String name, String size) {
        this.name = name;
        this.size = size;
    }
    public String getName() { return name; }
    public String getSize() { return size; }
}

class MyMultiFolder implements MultiFolder {
    private String name, size;
    private List<Folder> folders;
    public MyMultiFolder(String name, String size, List<Folder> folders) {
        this.name = name;
        this.size = size;
        this.folders = folders;
    }
    public String getName() { return name; }
    public String getSize() { return size; }
    public List<Folder> getFolders() { return folders; }
}

public class Main {
    public static void main(String[] args) {
        Folder f1 = new SimpleFolder("A", "SMALL");
        Folder f2 = new SimpleFolder("B", "MEDIUM");
        MultiFolder f3 = new MyMultiFolder("C", "LARGE", List.of(f1, f2));
        FileCabinet cabinet = new FileCabinet(List.of(f3));

        System.out.println(cabinet.findFolderByName("B")); // Optional[Folder B]
        System.out.println(cabinet.findFoldersBySize("SMALL").size()); // 1
        System.out.println(cabinet.count()); // 3
    }
}
