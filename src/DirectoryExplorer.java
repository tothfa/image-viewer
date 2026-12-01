import java.io.File;
import java.util.Arrays;

public class DirectoryExplorer {

    public Directory explore(File rootFile){
        Directory root = new Directory(rootFile, null);
        exploreRecursive(root);
        return root;
    }

    private void exploreRecursive(Directory currentDir){
        System.out.println(currentDir.getFile().getAbsolutePath());

        File[] content = currentDir.getFile().listFiles();

        if (content == null){
            System.out.println("A könyvtár nem olvasható.");
            return;
        }

        Arrays.sort(content);

        for (File element : content){
            if (element.isDirectory()){
                Directory currentDirectory = new Directory(element, currentDir);
                currentDir.addSubfolder(currentDirectory);
                exploreRecursive(currentDirectory);
            }else if (element.isFile() && isValidImage(element.getName())){
                currentDir.addImage(new ImageFile(element.getName()));
            }
        }

    }

    private boolean isValidImage(String fileName){
        if (fileName == null || fileName.isBlank()){
            return false;
        }

        int dotIdx = fileName.lastIndexOf('.');

        if (dotIdx <= 0 || dotIdx == fileName.length() - 1){
            return false;
        }

        String extension = fileName.substring(dotIdx + 1).toLowerCase();

        return extension.equals("png") || extension.equals("jpg") || extension.equals("jpeg");
    }

}
