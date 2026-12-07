package model;

public class ImageFile {
    private String imageFileName;

    public ImageFile(String imageFileName) {
        this.imageFileName = imageFileName;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public String getHtmlFileName() {
        int lastDotIndex = imageFileName.lastIndexOf('.');

        return imageFileName.substring(0, lastDotIndex) + ".html";
    }
}
