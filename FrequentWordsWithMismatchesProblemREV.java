import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;

//     the Frequent Words with Mismatches and Reverse Complements Problem. Find the most frequent k-mers 
//     (with mismatches and reverse complements) in a DNA string.
//     Input: A string Text as well as integers k and d. (You may assume k <= 12 and d <= 2.)
//     Output: All most frequent k-mers with up to d mismatches in Text.
/*
 We now redefine the Frequent Words Problem to account for both mismatches and reverse complements. 
 Recall that Pattern refers to the reverse complement of Pattern.

 Frequent Words with Mismatches and Reverse Complements Problem: Find the most frequent k-mers 
 (with mismatches and reverse complements) in a DNA string.
 Input: A DNA string Text as well as integers k and d.
 Output: All k-mers Pattern maximizing the sum Countd(Text, Pattern) + Countd(Text, Pattern)
 over all possible k-mers.

 CODE CHALLENGE: Solve the Frequent Words with Mismatches and Reverse Complements Problem.

 Sample Input:
 ACGTTGCATGTCGCATGATGCATGAGAGCT
 4 1

 Sample Output:
 ATGT ACAT
 */

public class FrequentWordsWithMismatchesProblemREV {
    private final String Line;
    private final int K;
    private final int D;
    private Hashtable<String, String> prefixes;
    private Hashtable<String, ArrayList<Integer>> kmersPositions;

    public FrequentWordsWithMismatchesProblemREV(String line, int k, int d) {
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
            ArrayList<Integer> positions = newBase.result();
            Reverse_Compliment rev = new Reverse_Compliment(element1);
            ApproximatePatternMatchingProblem newBaseRev = new ApproximatePatternMatchingProblem(
                    rev.string(), Line, D);
            positions.addAll(newBaseRev.result());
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
            if (kmersPositions.get(element1).size() == fq) {
                res.add(element1 + " " + fq);
                // Reverse_Compliment rev = new Reverse_Compliment(element1);
                // res.add(rev.string());
            }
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
        In in = new In("/Users/alex/Downloads/Salmonella_enterica.txt");
        String line = in.readLine();
        int d = 3;
        // int k = in.readInt();
        // int d = in.readInt();
        in.close();
        for (int k = 8; k < 13; k++) {

            long begin = System.currentTimeMillis();
            FrequentWordsWithMismatchesProblemREV asd = new FrequentWordsWithMismatchesProblemREV(
                    line, k, d);
            long end1 = System.currentTimeMillis();
            System.out.print((end1 - begin) + "ms ");
            ArrayList<String> posit = asd.result();
            for (String a : posit) {
                System.out.print(a + " ");
            }
            System.out.println(" k=" + k + " d=" + d);
        }
    }
}
