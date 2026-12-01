public class ImageFile {
    private String sourceName;

    public ImageFile(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getSourceName() {
        return sourceName;
    }

    public String getHtmlFileName(){
        int dotIdx = sourceName.lastIndexOf('.');
        return sourceName.substring(0, dotIdx) + ".html";
    }
}
