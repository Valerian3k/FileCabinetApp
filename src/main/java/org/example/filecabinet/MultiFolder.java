package org.example.filecabinet;

import java.util.List;

public interface MultiFolder extends Folder {
    List<Folder> getFolders();
}
