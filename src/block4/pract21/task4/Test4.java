package block4.pract21.task4;

import java.nio.file.Path;

public class Test4 {
    public static void main(String[] args) throws Exception {
        Path directory = args.length == 0 ? Path.of(".") : Path.of(args[0]);
        DirectoryContents.listAndPrintFirstFive(directory);
    }
}
