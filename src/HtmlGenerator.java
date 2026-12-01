import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class HtmlGenerator {
    public void generate(Directory currentDir){
        writeHtmlFile(currentDir.getFile(), "index.html", buildDirectoryHtml(currentDir));

        for (int i = 0; i < currentDir.getImages().size(); i++) {
            writeHtmlFile(currentDir.getFile(), currentDir.getImages().get(i).getHtmlFileName(), buildImageHtml(currentDir, i));
        }

        for (Directory subDir : currentDir.getSubfolders()){
            generate(subDir);
        }
    }

    private String buildDirectoryHtml(Directory dir){
        StringBuilder sbDir = new StringBuilder();

        if (!dir.isRoot()){
            sbDir.append("<li><a href=\"../index.html\">..</a></li>\n");
        }

        for (Directory subDir : dir.getSubfolders()){
            sbDir.append(String.format("<li><a href=\"%s/index.html\">%s</a></li>\n", subDir.getDirectoryName(), subDir.getDirectoryName()));
        }

        String directories = sbDir.isEmpty() ? "" : "<ul>\n" + sbDir + "</ul>\n";

        StringBuilder sbImages = new StringBuilder();

        for (ImageFile img : dir.getImages()){
            sbImages.append(String.format("<li><a href=\"%s\">%s</a></li>\n", img.getHtmlFileName(), img.getSourceName()));
        }

        String images = sbImages.isEmpty() ? "" : "<ul>\n" + sbImages + "</ul>\n";

        return """
            <!DOCTYPE html>
            <html lang="hu">
            <head>
                <meta charset="UTF-8">
                <title>%s</title>
            </head>
            <body>
                <h1><a href="%s">Start Page</a></h1>
                <hr>
                <h2>Directories</h2>
            %s    <hr>
                <h2>Images</h2>
            %s</body>
            </html>
            """.formatted(
                dir.getDirectoryName(),
                dir.getStartPagePath(),
                directories,
                images
        );
    }

    private String buildImageHtml(Directory currentDir, int index){
        List<ImageFile> images = currentDir.getImages();
        ImageFile current = images.get(index);

        boolean hasPrev = index > 0;
        boolean hasNext = index < images.size() - 1;

        String prevLink = hasPrev ? String.format("<a href=\"%s\"><<<</a>",
                images.get(index - 1).getHtmlFileName()) : "<<<";

        String nextLink = hasNext ? String.format("<a href=\"%s\">>>></a>",
                images.get(index + 1).getHtmlFileName()) : ">>>";

        String imgTag = String.format("<img src=\"%s\" alt=\"%s\" style=\"max-width: 90%%; height: auto;\">",
                current.getSourceName(),
                current.getSourceName());

        String imageElement = hasNext ? String.format("<a href=\"%s\">%s</a>",
                images.get(index + 1).getHtmlFileName(), imgTag) : imgTag;

        return """
            <!DOCTYPE html>
            <html lang="hu">
            <head>
                <meta charset="UTF-8">
                <title>%s</title>
            </head>
            <body>
                <h1><a href="%s">Start Page</a></h1>
                <hr>
                <p><a href="index.html">^^^</a></p>
                <p>%s %s %s</p>
            %s</body>
            </html>
            """.formatted(
                currentDir.getDirectoryName(),
                currentDir.getStartPagePath(),
                prevLink,
                current.getSourceName(),
                nextLink,
                imageElement
        );
    }

    private void writeHtmlFile(File targetDirectory, String fileName, String content){
        File targetPath = new File(targetDirectory, fileName);

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(targetPath, StandardCharsets.UTF_8))){
            writer.write(content);
        }catch (IOException e){
            System.out.println("Hiba a fájl írásakor (" + fileName + "): " + e.getMessage());
        }
    }
}
