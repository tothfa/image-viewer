package generator;

import model.Directory;
import model.ImageFile;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class HtmlGenerator {

    public void generateHtmlFiles(Directory currentDirectory) {
        String directoryIndexHtml = HtmlTemplates.createDirectoryIndexPage(currentDirectory);

        writeHtmlToFile(currentDirectory.getDirectoryFile(), "index.html", directoryIndexHtml);

        List<ImageFile> imageFiles = currentDirectory.getImageFiles();

        for (int i = 0; i < imageFiles.size(); i++) {
            String imagePageHtml = HtmlTemplates.createImageViewerPage(currentDirectory, i);

            writeHtmlToFile(currentDirectory.getDirectoryFile(), imageFiles.get(i).getHtmlFileName(), imagePageHtml);
        }

        for (Directory subdirectory : currentDirectory.getSubdirectories()) {
            generateHtmlFiles(subdirectory);
        }
    }

    private void writeHtmlToFile(File targetDirectory, String htmlFileName, String htmlContent) {
        File outputFile = new File(targetDirectory, htmlFileName);

        try (PrintWriter writer = new PrintWriter(outputFile, StandardCharsets.UTF_8)) {
            writer.print(htmlContent);
        } catch (IOException e) {
            System.out.println("Hiba a fájl írásakor (" + htmlFileName + "): " + e.getMessage());
        }
    }
}