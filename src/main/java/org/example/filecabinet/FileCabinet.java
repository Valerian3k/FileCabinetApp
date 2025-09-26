package org.example.filecabinet;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {
    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    public Optional<Folder> findFolderByName(String name) {
        return traverseFolders()
                .filter(f -> f.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return traverseFolders()
                .filter(f -> f.getSize().equals(size))
                .toList();
    }

    @Override
    public int count() {
        return (int) traverseFolders().count();
    }

    private Stream<Folder> traverseFolders() {
        return folders.stream().flatMap(this::flatten);
    }

    private Stream<Folder> flatten(Folder folder) {
        if (folder instanceof MultiFolder multi) {
            return Stream.concat(
                    Stream.of(multi),
                    multi.getFolders().stream().flatMap(this::flatten)
            );
        }
        return Stream.of(folder);
    }
}
