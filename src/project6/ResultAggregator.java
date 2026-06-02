package project6;

// ResultAggregator.java
public class ResultAggregator {

    private int totalLines = 0;
    private int totalWords = 0;
    private int totalChars = 0;

    public synchronized void addResult(int lines,
                                       int words,
                                       int chars) {

        totalLines += lines;
        totalWords += words;
        totalChars += chars;
    }

    public void printResults() {

        System.out.println("\n===== FINAL RESULTS =====");

        System.out.println("Total Lines: " + totalLines);
        System.out.println("Total Words: " + totalWords);
        System.out.println("Total Characters: " + totalChars);
    }
}
