package block4.pract21.task4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class DirectoryContents {
    public static List<Path> listAndPrintFirstFive(Path directory) throws IOException {
        try (Stream<Path> entries = Files.list(directory)) {
            List<Path> contents = entries.sorted().toList();
            contents.stream().limit(5).map(Path::getFileName).forEach(System.out::println);
            return contents;
        }
    }
}
