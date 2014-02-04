/*
 * Peptide Encoding Problem: Find substrings of a genome encoding a given amino acid sequence.
     Input: A DNA string Text and an amino acid string Peptide.
     Output: All substrings of Text encoding Peptide (if any such substrings exist).

CODE CHALLENGE: Solve the Peptide Encoding Problem.

Sample Input:
     ATGGCCATGGCCCCCAGAACTGAGATCAATAGTACCCGTATTAACGGGTGA
     MA

Sample Output:
     ATGGCC
     GGCCAT
     ATGGCC
 */

import java.util.ArrayList;
import java.lang.Math;

public class PeptideEncoding {
    private ArrayList<String> results;

    public PeptideEncoding(String line, String protein) {
        results = new ArrayList<String>();
        Reverse_Compliment rLine = new Reverse_Compliment(line);

        for (int k = 0; k < 3; k++) {
            String nLine = rLine.string().substring(k);
            DNA2RNA newRNA = new DNA2RNA(nLine);

            ProteinTranslation trans = new ProteinTranslation(newRNA.RNA());
            String translatedLine = trans.protein();
            String fullString = protein + "&" + translatedLine;
            int[] z = zFunction(fullString);
            int protLen = protein.length();
            int size = z.length;
            for (int i = protLen; i < size; i++) {
                if (z[i] == protLen) {
                    Reverse_Compliment rLine2 = new Reverse_Compliment(
                            nLine.substring((i - protLen - 1) * 3,
                                    (i - protLen - 1) * 3 + (3 * protLen)));
                    results.add(rLine2.string());
                }
            }
        }
        for (int k = 0; k < 3; k++) {
            String nLine = line.substring(k);
            DNA2RNA newRNA = new DNA2RNA(nLine);

            ProteinTranslation trans = new ProteinTranslation(newRNA.RNA());
            String translatedLine = trans.protein();
            String fullString = protein + "&" + translatedLine;
            int[] z = zFunction(fullString);
            int protLen = protein.length();
            int size = z.length;
            for (int i = protLen; i < size; i++) {
                if (z[i] == protLen) {
                    results.add(nLine.substring((i - protLen - 1) * 3, (i
                            - protLen - 1)
                            * 3 + (3 * protLen)));
                }
            }
        }

    }

    private int[] zFunction(String line) {
        int len = line.length();
        int[] z = new int[len];
        z[0] = 0;
        for (int i = 1, left = 0, right = 0; i < len; i++) {
            if (i <= right)
                z[i] = Math.min(right - i + 1, z[i - left]);
            while (i + z[i] < len && line.charAt(z[i]) == line.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }
        return z;
    }

    public ArrayList<String> result() {
        return results;
    }

    public static <E> void main(String[] args) {
        In in = new In("/Users/alex/Downloads/B_brevis.txt");
        String line = "";
        String protein = "V";
        long begin = System.currentTimeMillis();
        while (in.hasNextLine()) {
            String addline = in.readLine();

            line += addline;

        }
        in.close();
        long end1 = System.currentTimeMillis();
        System.out.println("reading completed " + (end1 - begin) / 1000 / 60.0
                + " minutes");
        PeptideEncoding asd = new PeptideEncoding(line, protein);
        long end2 = System.currentTimeMillis();
        System.out.println((end2 - end1) / 1000 / 60 + "minutes"
                + "total amount of occurrences is " + asd.result().size());

        for (String a : asd.result())
            System.out.println(a);
    }
}
