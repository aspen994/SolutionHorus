import java.util.*;
import java.util.stream.Collectors;

public class FileCabinet implements Cabinet {

    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders != null ? folders : new ArrayList<>();
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null) return Optional.empty();
        return flattenFolders(folders).stream()
                .filter(f -> name.equals(f.getName()))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        if (size == null) return Collections.emptyList();
        return flattenFolders(folders).stream()
                .filter(f -> size.equals(f.getSize()))
                .collect(Collectors.toList());
    }

    @Override
    public int count() {
        return flattenFolders(folders).size();
    }

    /**
     * Pomocnicza metoda, która zwraca płaską listę wszystkich folderów
     * (zarówno zwykłych, jak i zagnieżdżonych MultiFolderów).
     */
    private List<Folder> flattenFolders(List<Folder> input) {
        List<Folder> result = new ArrayList<>();
        for (Folder f : input) {
            result.add(f);
            if (f instanceof MultiFolder) {
                result.addAll(flattenFolders(((MultiFolder) f).getFolders()));
            }
        }
        return result;
    }
}
