import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;

//     Frequent Words with Mismatches Problem: Find the most frequent k-mers with mismatches in a string.
//     Input: A string Text as well as integers k and d. (You may assume k <= 12 and d <= 2.)
//     Output: All most frequent k-mers with up to d mismatches in Text.
/*
 * A most frequent k-mer with up to d mismatches in Text is simply a string Pattern maximizing Countd(Text, Pattern) 
 * among all k-mers. Note that Pattern does not need to actually appear as a substring of Text; for example, 
 * as we saw above, AAAAA is the most frequent 5-mer with 1 mismatch in AACAAGCTGATAAACATTTAAAGAG, even though 
 * it does not appear exactly in this string. Keep this in mind while solving the following problem:

 Frequent Words with Mismatches Problem: Find the most frequent k-mers with mismatches in a string.
 Input: A string Text as well as integers k and d. (You may assume k <= 12 and d <= 3.)
 Output: All most frequent k-mers with up to d mismatches in Text.

 CODE CHALLENGE: Solve the Frequent Words with Mismatches Problem.

 Sample Input:
 ACGTTGCATGTCGCATGATGCATGAGAGCT 4 1
 Sample Output:
 GATG ATGC ATGT
 */
public class FrequentWordsWithMismatchesProblem {
    private final String Line;
    private final int K;
    private final int D;
    private Hashtable<String, String> prefixes;
    private Hashtable<String, ArrayList<Integer>> kmersPositions;

    public FrequentWordsWithMismatchesProblem(String line, int k, int d) {
        prefixes = new Hashtable<String, String>();
        kmersPositions = new Hashtable<String, ArrayList<Integer>>();
        Line = line;
        K = k;
        D = d;
        initPrefixes();

        for (Enumeration<String> e = prefixes.keys(); e.hasMoreElements();) {
            String element1 = e.nextElement();
            ApproximatePatternMatchingProblem newBase = new ApproximatePatternMatchingProblem(
                    element1, Line, D);
            kmersPositions.put(element1, newBase.result());
        }
    }

    public Hashtable<String, ArrayList<Integer>> resultHash() {
        return kmersPositions;
    }

    private void initPrefixes() {
        int len = Line.length() - K;
        for (int i = 0; i < len; i++) {
            String temp = Line.substring(i, i + K);
            put(temp, D);
        }

    }

    public ArrayList<String> result() {
        int fq = 0;
        ArrayList<String> res = new ArrayList<String>();
        for (Enumeration<String> e = kmersPositions.keys(); e.hasMoreElements();) {
            String element1 = e.nextElement();
            if (kmersPositions.get(element1).size() > fq)
                fq = kmersPositions.get(element1).size();
        }
        for (Enumeration<String> e = kmersPositions.keys(); e.hasMoreElements();) {
            String element1 = e.nextElement();
            if (kmersPositions.get(element1).size() == fq)
                res.add(element1);
        }
        return res;
    }

    private void put(String string, int count) {
        this.prefixes.put(string, string);
        if (count == 0)
            return;
        int length = string.length();
        for (int i = 0; i < length; i++) {
            if (string.charAt(i) == 'A') {
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringT, count - 1);
                put(stringC, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'T') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringC, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'C') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringT, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'G') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringT, count - 1);
                put(stringC, count - 1);
            }
        }
    }

    public static <E> void main(String[] args) {
        In in = new In("/Users/alex/Downloads/dataset_8_4-3.txt");
        String line = in.readLine();
        int k = in.readInt();
        int d = in.readInt();
        in.close();
        long begin = System.currentTimeMillis();
        FrequentWordsWithMismatchesProblem asd = new FrequentWordsWithMismatchesProblem(
                line, k, d);
        long end1 = System.currentTimeMillis();
        Hashtable<String, ArrayList<Integer>> posi = asd.resultHash();
        // ArrayList<String> posi = asd.result();
        //
        // for(String a: posi) {
        // System.out.print(a+ " ");
        // }
        // System.out.println("");

        System.out.println((end1 - begin) + "ms");

        for (Enumeration<String> e = posi.keys(); e.hasMoreElements();) {
            String element1 = e.nextElement();

            if (element1.equals("ATGA")) {
                System.out.print(element1 + " ");

                ArrayList<Integer> positions1 = posi.get(element1);
                for (int s : positions1) {
                    System.out.print(s + " ");
                }
            }

        }
        System.out.println("");
        ArrayList<String> posit = asd.result();
        for (String a : posit) {
            System.out.print(a + " ");
        }

    }

}
