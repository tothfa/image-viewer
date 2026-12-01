import java.io.File;

public class Main {

    static void main(String[] args) {
        if (args.length == 0){
            System.out.println("Hiba: adjon meg egy könyvtár elérési útját.");
            return;
        }

        File rootFile = new File(args[0]);
        if (!rootFile.isDirectory()){
            System.out.println("Hiba: adjon meg egy érvényes könyvtárat.");
            return;
        }else{
            System.out.println("Sikeres könyvtárbeolvasás.");
        }

        DirectoryExplorer explorer = new DirectoryExplorer();

        Directory root = explorer.explore(rootFile);

        HtmlGenerator generator = new HtmlGenerator();

        generator.generate(root);
    }
}
