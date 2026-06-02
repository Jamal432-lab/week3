package project6;

// Main.java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        ResultAggregator aggregator =
                new ResultAggregator();

        ExecutorService executor =
                Executors.newFixedThreadPool(4);

        // Add file paths (update with your real files)
        String[] files = {
                "file1.txt",
                "file2.txt",
                "file3.txt"
        };

        for (String file : files) {

            executor.execute(
                    new FileTask(file, aggregator)
            );
        }

        executor.shutdown();

        while (!executor.isTerminated()) {
            // wait for all threads
        }

        aggregator.printResults();
    }
}