import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Directory {
    private File file;
    private String directoryName;
    private Directory parent;
    private List<Directory> subfolders;
    private List<ImageFile> images;

    public Directory(File file, Directory parent) {
        this.file = file;
        this.directoryName = file.getName();
        this.parent = parent;
        this.subfolders = new ArrayList<>();
        this.images = new ArrayList<>();
    }

    public File getFile() {
        return file;
    }

    public String getDirectoryName() {
        return directoryName;
    }

    public List<Directory> getSubfolders() {
        return subfolders;
    }

    public List<ImageFile> getImages() {
        return images;
    }

    public boolean isRoot(){
        return parent == null;
    }

    public String getStartPagePath(){
        if (isRoot()){
            return "index.html";
        }
        return "../" + parent.getStartPagePath();
    }

    public void addSubfolder(Directory directory){
        if (directory == null){
            return;
        }

        subfolders.add(directory);
    }

    public void addImage(ImageFile image){
        if (image == null){
            return;
        }

        images.add(image);
    }


}
