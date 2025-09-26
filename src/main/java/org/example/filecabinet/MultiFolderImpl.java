package org.example.filecabinet;

import java.util.List;

public class MultiFolderImpl implements MultiFolder {
    private final String name;
    private final List<Folder> folders;

    public MultiFolderImpl(String name, List<Folder> folders) {
        this.name = name;
        this.folders = folders;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSize() {
        return "variable";
    }

    @Override
    public List<Folder> getFolders() {
        return folders;
    }

    @Override
    public String toString() {
        return "MultiFolder{name='" + getName() + "', folders=" + getFolders() + "}";
    }

}
