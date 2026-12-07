package explorer;

import model.Directory;
import model.ImageFile;

import java.io.File;
import java.util.Arrays;

public class DirectoryExplorer {

    public Directory scanDirectoryTree(File rootDirectoryFile) {
        Directory rootDirectory = new Directory(rootDirectoryFile, 0);

        scanDirectoryRecursively(rootDirectory);

        return rootDirectory;
    }

    private void scanDirectoryRecursively(Directory currentDirectory) {
        System.out.println("Az alábbi mappa kerül éppen feldolgozásra: " + currentDirectory.getDirectoryFile().getAbsolutePath());

        File[] directoryEntries = currentDirectory.getDirectoryFile().listFiles();

        if (directoryEntries == null) {
            System.out.println("A könyvtár nem olvasható.");
            return;
        }

        Arrays.sort(directoryEntries);

        for (File entry : directoryEntries) {
            if (entry.isDirectory()) {
                Directory childDirectory = new Directory(entry, currentDirectory.getDepth() + 1);

                currentDirectory.addSubdirectory(childDirectory);

                scanDirectoryRecursively(childDirectory);
            } else if (entry.isFile() && isSupportedImageFile(entry.getName())) {
                currentDirectory.addImageFile(new ImageFile(entry.getName()));
            }
        }
    }

    private boolean isSupportedImageFile(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');

        if (lastDotIndex <= 0 || lastDotIndex == fileName.length() - 1) {
            return false;
        }

        String fileExtension = fileName.substring(lastDotIndex + 1).toLowerCase();

        return fileExtension.equals("png") || fileExtension.equals("jpg") || fileExtension.equals("jpeg");
    }

}
