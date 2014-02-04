import java.util.ArrayList;
import java.util.Hashtable;

//Approximate Pattern Matching Problem: Find all approximate occurrences of a pattern in a string.
//     Input: Two strings Pattern and Text along with an integer d.
//     Output: All positions where Pattern appears in Text with at most d mismatches.

/*
 * We say that position i in k-mers p1 ... pk and q1 ... qk is a mismatch if pi != qi. For example, 
 * CGAAT and CGGAC have two mismatches. Our observation that a DnaA box may appear with slight variations 
 * leads to the following generalization of the Pattern Matching Problem:

 Approximate Pattern Matching Problem: Find all approximate occurrences of a pattern in a string.
 Input: Two strings Pattern and Text along with an integer d.
 Output: All positions where Pattern appears in Text with at most d mismatches.

 CODE CHALLENGE: Solve the Approximate Pattern Matching Problem.

 Sample Input:
 ATTCTGGA
 CGCCCGAATCCAGAACGCATTCCCATATTTCGGGACCACTGGCCTCCACGGTACGGACGTCAATCAAAT
 3

 Sample Output:
 6 7 26 27
 */

public class ApproximatePatternMatchingProblem {
    private ArrayList<Integer> table;

    public ApproximatePatternMatchingProblem(String pattern, String string,
            int d) {
        table = new ArrayList<Integer>();
        int len = string.length() - pattern.length() + 1;
        int patternLen = pattern.length();
        dict dict = new dict(pattern, d);
        Hashtable<String, String> dictionary = dict.result();
        for (int i = 0; i < len; i++) {
            if (dictionary.containsKey(string.substring(i, i + patternLen))) {
                this.table.add(i);
            }
        }
    }

    public ApproximatePatternMatchingProblem(String pattern, String string,
            int d, int exact) {
        table = new ArrayList<Integer>();
        int len = string.length() - pattern.length() + 1;
        int patternLen = pattern.length();
        dict dict = new dict(pattern, d, exact);
        Hashtable<String, String> dictionary = dict.result();
        for (int i = 0; i < len; i++) {
            if (dictionary.containsKey(string.substring(i, i + patternLen))) {
                this.table.add(i);
            }
        }
    }

    public ArrayList<Integer> result() {
        return this.table;
    }

    private class dict {
        private Hashtable<String, String> table;

        public dict(String string, int len) {
            table = new Hashtable<String, String>();
            put(string, len);
        }

        public dict(String string, int len, int exact) {
            table = new Hashtable<String, String>();
            if (exact == 1) {
                putExact(string, len);
            } else
                put(string, len);
        }

        public Hashtable<String, String> result() {
            return this.table;
        }

        private void putExact(String string, int count) { // returns occurrences
                                                          // with the hamming
                                                          // distance = EXACTLY
                                                          // d

            if (count == 0) {
                this.table.put(string, string);
                return;
            }

            int length = string.length();
            for (int i = 0; i < length; i++) {
                if (string.charAt(i) == 'A') {
                    String stringT = string.substring(0, i) + 'T'
                            + string.substring(i + 1);
                    String stringC = string.substring(0, i) + 'C'
                            + string.substring(i + 1);
                    String stringG = string.substring(0, i) + 'G'
                            + string.substring(i + 1);
                    putExact(stringT, count - 1);
                    putExact(stringC, count - 1);
                    putExact(stringG, count - 1);
                } else if (string.charAt(i) == 'T') {
                    String stringA = string.substring(0, i) + 'A'
                            + string.substring(i + 1);
                    String stringC = string.substring(0, i) + 'C'
                            + string.substring(i + 1);
                    String stringG = string.substring(0, i) + 'G'
                            + string.substring(i + 1);
                    putExact(stringA, count - 1);
                    putExact(stringC, count - 1);
                    putExact(stringG, count - 1);
                } else if (string.charAt(i) == 'C') {
                    String stringA = string.substring(0, i) + 'A'
                            + string.substring(i + 1);
                    String stringT = string.substring(0, i) + 'T'
                            + string.substring(i + 1);
                    String stringG = string.substring(0, i) + 'G'
                            + string.substring(i + 1);
                    putExact(stringA, count - 1);
                    putExact(stringT, count - 1);
                    putExact(stringG, count - 1);
                } else if (string.charAt(i) == 'G') {
                    String stringA = string.substring(0, i) + 'A'
                            + string.substring(i + 1);
                    String stringT = string.substring(0, i) + 'T'
                            + string.substring(i + 1);
                    String stringC = string.substring(0, i) + 'C'
                            + string.substring(i + 1);
                    putExact(stringA, count - 1);
                    putExact(stringT, count - 1);
                    putExact(stringC, count - 1);
                }
            }
        }

        private void put(String string, int count) {
            this.table.put(string, string);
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
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/dataset_8_3.txt.txt");
        String pattern = in.readLine();
        String line = in.readLine();
        int d = in.readInt();
        in.close();

        ApproximatePatternMatchingProblem base = new ApproximatePatternMatchingProblem(
                pattern, line, d);
        ArrayList<Integer> a = base.result();
        for (int f : a) {
            System.out.print(f + " ");
        }
    }
}
