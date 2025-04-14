package CERTIFCATE;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathsExample {
    public static void main(String[] args) {
        mainExample();

        relativize();
    }

    private static void relativize() {
        System.out.println("\n relativize");
        Path path1 = Paths.get("/home/user/projects/myapp/src");
        Path path2 = Paths.get("/home/user/projects/myapp/docs/readme.md");
        Path path3 = Paths.get("/projects/myapp/docs/readme.md");
        Path path4 = Paths.get("/user/foo.txt");

        Path relative = path1.relativize(path2);
        Path relative2 = path2.relativize(path1);
        Path relative3 = path1.relativize(path3);
        Path relative4 = path1.relativize(path4);
        System.out.println(relative);
        System.out.println(relative2);
        System.out.println(relative3);
        System.out.println(relative4);
    }

    private static void mainExample() {
        Path projectDir = Paths.get("/home/user/projects/myapp");
        Path srcDir = projectDir.resolve("src/main/java");

        System.out.println("Project Dir     : " + projectDir);
        System.out.println("Source Dir      : " + srcDir);

        // Let's get the relative path from projectDir to srcDir
        Path relative = projectDir.relativize(srcDir);
        System.out.println("Relative Path   : " + relative);

        // Resolve a file within srcDir
        Path filePath = srcDir.resolve("com/example/Main.java");
        System.out.println("File Path       : " + filePath);

        // Normalize a path with ".." or "."
        Path messyPath = Paths.get("/home/user/projects/myapp/./src/../src/main/../main/java");
        Path normalized = messyPath.normalize();
        System.out.println("Normalized Path : " + normalized);

        // Convert to absolute path
        Path relativeToHome = Paths.get("docs/readme.txt");
        Path absolute = relativeToHome.toAbsolutePath();
        System.out.println("Absolute Path   : " + absolute);
    }
}
