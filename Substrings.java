// Generates all possible substrings of the given string

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Hashtable;
import java.util.Scanner;

public class Substrings {
    private Hashtable<String, String> table;

    public Substrings(String string) {
        table = new Hashtable<String, String>();
        int len = string.length();
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j <= len; j++) {
                table.put(string.substring(i, j), string.substring(i, j));
            }
        }

    }

    public Substrings(String string, int k) {
        table = new Hashtable<String, String>();
        int len = string.length();
        for (int i = 0; i < len - k + 1; i++) {
            table.put(string.substring(i, i + k), string.substring(i, i + k));
        }

    }

    public String[] subs() {
        return table.values().toArray(new String[table.size()]);
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_96_3-2.txt"));
        String text = sc.nextLine();
        sc.close();
        Substrings s = new Substrings(text);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : s.subs()) {
            System.out.println(a + ", ");
        }

    }
}
