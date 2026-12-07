package generator;

import model.Directory;
import model.ImageFile;

import java.util.List;

public class HtmlTemplates {

    public static String createDirectoryIndexPage(Directory directory) {
        String pageBodyContent = """
                <h2>Directories</h2>
                %s <hr>
                <h2>Images</h2>
                %s""".formatted(
                createSubdirectoriesHtmlList(directory),
                createImagesHtmlList(directory)
        );

        return wrapInHtmlDocument(directory.getDirectoryName(), directory.getRelativePathToRootIndex(), pageBodyContent);
    }

    public static String createImageViewerPage(Directory currentDirectory, int currentImageIndex) {
        List<ImageFile> imageFiles = currentDirectory.getImageFiles();
        ImageFile currentImage = imageFiles.get(currentImageIndex);

        boolean hasPreviousImage = currentImageIndex > 0;
        boolean hasNextImage = currentImageIndex < imageFiles.size() - 1;

        String previousImageLink = hasPreviousImage
                ? String.format("<a href=\"%s\">&lt;&lt;&lt;</a>", imageFiles.get(currentImageIndex - 1).getHtmlFileName())
                : "&lt;&lt;&lt;";

        String nextImageLink = hasNextImage
                ? String.format("<a href=\"%s\">&gt;&gt;&gt;</a>", imageFiles.get(currentImageIndex + 1).getHtmlFileName())
                : "&gt;&gt;&gt;";

        String imageHtmlTag = String.format(
                "<img src=\"%s\" alt=\"%s\" style=\"max-width: 90%%; height: auto;\">",
                currentImage.getImageFileName(),
                currentImage.getImageFileName()
        );

        String clickableImageHtml = hasNextImage
                ? String.format("<a href=\"%s\">%s</a>", imageFiles.get(currentImageIndex + 1).getHtmlFileName(), imageHtmlTag)
                : imageHtmlTag;

        String pageBodyContent = """
                    <p><a href="index.html">^^^</a></p>
                    <p>%s %s %s</p>
                    %s
                """.formatted(previousImageLink, currentImage.getImageFileName(), nextImageLink, clickableImageHtml);

        return wrapInHtmlDocument(currentImage.getImageFileName(), currentDirectory.getRelativePathToRootIndex(), pageBodyContent);
    }

    private static String createSubdirectoriesHtmlList(Directory directory) {
        if (directory.isRootDirectory() && directory.getSubdirectories().isEmpty()) {
            return "";
        }

        StringBuilder listHtmlBuilder = new StringBuilder("<ul>\n");
        if (!directory.isRootDirectory()) {
            listHtmlBuilder.append("<li><a href=\"../index.html\">..</a></li>\n");
        }

        for (Directory subdirectory : directory.getSubdirectories()) {
            listHtmlBuilder.append(String.format("<li><a href=\"%s/index.html\">%s</a></li>\n",
                    subdirectory.getDirectoryName(), subdirectory.getDirectoryName()));
        }

        listHtmlBuilder.append("</ul>\n");

        return listHtmlBuilder.toString();
    }

    private static String createImagesHtmlList(Directory directory) {
        if (directory.getImageFiles().isEmpty()) {
            return "";
        }

        StringBuilder listHtmlBuilder = new StringBuilder("<ul>\n");
        for (ImageFile imageFile : directory.getImageFiles()) {
            listHtmlBuilder.append(String.format("<li><a href=\"%s\">%s</a></li>\n",
                    imageFile.getHtmlFileName(), imageFile.getImageFileName()));
        }
        listHtmlBuilder.append("</ul>\n");

        return listHtmlBuilder.toString();
    }

    private static String wrapInHtmlDocument(String pageTitle, String relativePathToRootIndex, String bodyContent) {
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
                %s</body>
                </html>
                """.formatted(pageTitle, relativePathToRootIndex, bodyContent);
    }
}