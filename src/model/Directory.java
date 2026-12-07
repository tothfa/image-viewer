package model;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Directory {
    private File directoryFile;
    private String directoryName;
    private int depth;
    private List<Directory> subdirectories;
    private List<ImageFile> imageFiles;

    public Directory(File directoryFile, int depth) {
        this.directoryFile = directoryFile;
        this.directoryName = directoryFile.getName();
        this.depth = depth;
        this.subdirectories = new ArrayList<>();
        this.imageFiles = new ArrayList<>();
    }

    public File getDirectoryFile() {
        return directoryFile;
    }

    public String getDirectoryName() {
        return directoryName;
    }

    public int getDepth() {
        return depth;
    }

    public List<Directory> getSubdirectories() {
        return subdirectories;
    }

    public List<ImageFile> getImageFiles() {
        return imageFiles;
    }

    public boolean isRootDirectory() {
        return depth == 0;
    }

    public String getRelativePathToRootIndex() {
        return "../".repeat(depth) + "index.html";
    }

    public void addSubdirectory(Directory subdirectory) {
        if (subdirectory == null) {
            return;
        }

        subdirectories.add(subdirectory);
    }

    public void addImageFile(ImageFile imageFile) {
        if (imageFile == null) {
            return;
        }

        imageFiles.add(imageFile);
    }


}
