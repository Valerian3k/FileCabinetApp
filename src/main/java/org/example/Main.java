package org.example;

import org.example.filecabinet.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Folder f1 = new FolderImpl("Documents", "SMALL");
        Folder f2 = new FolderImpl("Photos", "LARGE");
        Folder f3 = new FolderImpl("Videos", "LARGE");

        MultiFolder multi = new MultiFolderImpl("Work", List.of(f1, f2));
        FileCabinet cabinet = new FileCabinet(List.of(multi, f3));

        System.out.println("Find folder by name 'Documents':");
        System.out.println(cabinet.findFolderByName("Documents").orElse(null));

        System.out.println("\nFind folders by size 'LARGE':");
        cabinet.findFoldersBySize("LARGE").forEach(System.out::println);

        System.out.println("\nTotal folder count:");
        System.out.println(cabinet.count());
    }
}