# FileCabinetApp

## PL – Opis projektu

**FileCabinetApp** to prosty projekt w Javie, który implementuje strukturę szafki na pliki z folderami i folderami zagnieżdżonymi. Projekt pozwala:

- Znaleźć folder po nazwie (`findFolderByName`)
- Znaleźć wszystkie foldery o określonym rozmiarze (`findFoldersBySize`)
- Policzyć wszystkie foldery w strukturze (`count`)

Projekt wykorzystuje:

- Interfejsy: `Cabinet`, `Folder`, `MultiFolder`
- Klasy implementujące te interfejsy: `FileCabinet`, `FolderImpl`, `MultiFolderImpl`
- Nowoczesne funkcje Javy: `Stream`, `Optional`

### Struktura projektu

```
FileCabinetApp/
 ├─ src/main/java/org/example/filecabinet/
 │   ├─ Cabinet.java
 │   ├─ Folder.java
 │   ├─ MultiFolder.java
 │   ├─ FolderImpl.java
 │   ├─ MultiFolderImpl.java
 │   ├─ FileCabinet.java
 │   └─ Main.java
 └─ README.md
```

### Jak uruchomić

1. Otwórz projekt w IDE (IntelliJ, Eclipse, NetBeans) lub skorzystaj z terminala.  
2. Skopiuj wszystkie pliki do pakietu `org.example.filecabinet`.  
3. Uruchom klasę `Main.java`.  
4. Program wypisze przykładowe wyniki działania metod `findFolderByName`, `findFoldersBySize` i `count`.

### Przykładowy wynik działania

```
Find folder by name 'Documents':
Folder{name='Documents', size='SMALL'}

Find folders by size 'LARGE':
Folder{name='Photos', size='LARGE'}
Folder{name='Videos', size='LARGE'}

Total folder count:
4
```

---

## EN – Project Description

**FileCabinetApp** is a simple Java project that implements a file cabinet structure with folders and nested folders. The project allows you to:

- Find a folder by name (`findFolderByName`)
- Find all folders of a specific size (`findFoldersBySize`)
- Count all folders in the structure (`count`)

The project uses:

- Interfaces: `Cabinet`, `Folder`, `MultiFolder`
- Classes implementing these interfaces: `FileCabinet`, `FolderImpl`, `MultiFolderImpl`
- Modern Java features: `Stream`, `Optional`

### Project structure

```
FileCabinetApp/
 ├─ src/main/java/org/example/filecabinet/
 │   ├─ Cabinet.java
 │   ├─ Folder.java
 │   ├─ MultiFolder.java
 │   ├─ FolderImpl.java
 │   ├─ MultiFolderImpl.java
 │   ├─ FileCabinet.java
 │   └─ Main.java
 └─ README.md
```

### How to run

1. Open the project in an IDE (IntelliJ, Eclipse, NetBeans) or use the terminal.  
2. Copy all files into the package `org.example.filecabinet`.  
3. Run the `Main.java` class.  
4. The program will display example results for `findFolderByName`, `findFoldersBySize`, and `count` methods.

### Example output

```
Find folder by name 'Documents':
Folder{name='Documents', size='SMALL'}

Find folders by size 'LARGE':
Folder{name='Photos', size='LARGE'}
Folder{name='Videos', size='LARGE'}

Total folder count:
4
```