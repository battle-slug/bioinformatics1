/*
In 1993, Manber and Myers introduced suffix arrays as a memory-efficient alternative to suffix trees. 
To construct SuffixArray(Text), we first sort all suffixes of Text lexicographically, assuming that '$' 
comes first in the alphabet. For example, here is the list of suffixes of Text = "panamabananas$", 
along with their starting positions in Text:

Constructing Suffix Array Problem: Construct the suffix array of a string.
     Input: A string Text.
     Output: SuffixArray(Text).

CODE CHALLENGE: Solve the Constructing Suffix Array Problem.

Sample Input:
     AACGATAGCGGTAGA$

Sample Output:
     15, 14, 0, 1, 12, 6, 4, 2, 8, 13, 3, 7, 9, 10, 11, 5

 * 3-way Radix Quicksort without explicitly storing suffixes, but their starting positions only
 *
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ConstructingSuffixArray {
    private int[] result;
    private int len;
    private String text;

    public ConstructingSuffixArray(String text1) {
        text = text1;
        len = text.length();
        result = new int[len];
        for (int i = 0; i < len; i++) {
            result[i] = i;
        }
        sort(result);
    }

    private void sort(int[] substrings) {
        sort(substrings, 0, substrings.length - 1, 0);
    }

    private void sort(int[] substrings, int lo, int hi, int d) {
        if (hi <= lo)
            return;
        int lt = lo, gt = hi;
        int v = text.substring(substrings[lo]).charAt(d);
        int i = lo + 1;
        while (i <= gt) {
            int t = text.substring(substrings[i]).charAt(d);
            if (t < v)
                exch(substrings, lt++, i++);
            else if (t > v)
                exch(substrings, i, gt--);
            else
                i++;
        }
        sort(substrings, lo, lt - 1, d);
        if (v >= 0)
            sort(substrings, lt, gt, d + 1);
        sort(substrings, gt + 1, hi, d);
    }

    private void exch(int[] substrings, int i, int j) {
        int temp = substrings[i];
        substrings[i] = substrings[j];
        substrings[j] = temp;

    }

    public int[] out() {
        return result;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_96_3-2.txt"));
        String text = sc.nextLine();
        sc.close();
        ConstructingSuffixArray s = new ConstructingSuffixArray(text);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (int a : s.out()) {
            System.out.print(a + ", ");
        }

    }
}
