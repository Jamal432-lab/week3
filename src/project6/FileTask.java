package project6;

// FileTask.java
public class FileTask implements Runnable {

    private String filePath;
    private ResultAggregator aggregator;

    public FileTask(String filePath,
                    ResultAggregator aggregator) {

        this.filePath = filePath;
        this.aggregator = aggregator;
    }

    @Override
    public void run() {

        FileProcessor.processFile(filePath, aggregator);
    }
}
