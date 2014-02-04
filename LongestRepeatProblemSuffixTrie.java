import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Scanner;

public class LongestRepeatProblemSuffixTrie {
    private String longest;
    private int number;

    public LongestRepeatProblemSuffixTrie(String text) {
        // Not solved
    }

    public String result() {
        return longest;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_94_8.txt"));
        String text = sc.nextLine();
        sc.close();
        LongestRepeatProblemSuffixTrie s = new LongestRepeatProblemSuffixTrie(
                text);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.result());
    }
}
