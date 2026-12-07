import java.io.File;

import explorer.DirectoryExplorer;
import generator.HtmlGenerator;
import model.Directory;

public class Main {

    static void main(String[] args) {
        if (args.length == 0){
            System.out.println("Hiba: adjon meg egy könyvtár elérési útját.");
            return;
        }

        File rootDirectoryFile = new File(args[0]);
        if (!rootDirectoryFile.isDirectory()){
            System.out.println("Hiba: adjon meg egy érvényes könyvtárat.");
            return;
        }else{
            System.out.println("Sikeres könyvtárbeolvasás.");
        }

        DirectoryExplorer directoryExplorer = new DirectoryExplorer();

        Directory rootDirectory = directoryExplorer.scanDirectoryTree(rootDirectoryFile);

        HtmlGenerator htmlGenerator = new HtmlGenerator();

        htmlGenerator.generateHtmlFiles(rootDirectory);
    }
}
