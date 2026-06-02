package project6;

// FileProcessor.java
import java.nio.file.*;
import java.io.IOException;
import java.util.List;

public class FileProcessor {

    public static void processFile(String filePath,
                                   ResultAggregator aggregator) {

        int lines = 0;
        int words = 0;
        int chars = 0;

        try {

            List<String> allLines =
                    Files.readAllLines(
                            Paths.get(filePath)
                    );

            for (String line : allLines) {

                lines++;

                chars += line.length();

                String[] wordArray =
                        line.trim().split("\\s+");

                if (!line.trim().isEmpty()) {
                    words += wordArray.length;
                }
            }

            System.out.println(
                    Thread.currentThread().getName()
                            + " processed: " + filePath
            );

            System.out.println(
                    "Lines: " + lines +
                            " Words: " + words +
                            " Chars: " + chars
            );

            aggregator.addResult(lines, words, chars);

        } catch (IOException e) {

            System.out.println(
                    "Error reading file: " + filePath
            );
        }
    }
}