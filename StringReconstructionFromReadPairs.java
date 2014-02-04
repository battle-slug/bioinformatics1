/*
 * 
 * As the question on the preceding step illustrates, not every Eulerian path in the paired de Bruijn
 *  graph constructed from (k,d)-mer composition spells out a solution of the String Reconstruction from Read-Pairs Problem.

CODE CHALLENGE: Solve the String Reconstruction from Read-Pairs Problem.
     Input: An integer d followed by a collection of paired k-mers PairedReads.
     Output: A string Text with (k, d)-mer composition equal to PairedReads.

Sample Input:
     2
     GAGA|TTGA
     TCGT|GATG
     CGTG|ATGT
     TGGT|TGAG
     GTGA|TGTT
     GTGG|GTGA
     TGAG|GTTG
     GGTC|GAGA
     GTCG|AGAT

Sample Output:
     GTGGTCGTGAGATGTTGA
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Scanner;

public class StringReconstructionFromReadPairs {

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Hashtable<String, String> allData = new Hashtable<String, String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_58_14.txt"));
        ArrayList<String> DnaFull = new ArrayList<String>();
        int d = sc.nextInt();
        String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            String[] dnaS = dna.split("\\|");
            Dna.add(dnaS[0].substring(1));
            Dna.add(dnaS[0].substring(0, dnaS[0].length() - 1));
            allData.put(dnaS[0], dnaS[1]);
            DnaFull.add(dnaS[0].substring(0, dnaS[0].length() - 1) + "|"
                    + dnaS[1].substring(0, dnaS[1].length() - 1));
            DnaFull.add(dnaS[0].substring(1) + "|" + dnaS[1].substring(1));
            // DnaFull.add(dna);
        }
        sc.close();
        OverlapGraphProblem s = new OverlapGraphProblem(DnaFull, 1);
        long end1 = System.currentTimeMillis();
        System.out.println("Generating graph took " + (end1 - begin) + "ms");
        ArrayList<String> output = s.overlapsWOrepeats();
        EulerianPath path = new EulerianPath(output);
        long end2 = System.currentTimeMillis();
        System.out.println("Defining path took " + (end2 - end1) + "ms");
        String[] output1 = path.path();
        String string = output1[0].split("\\|")[0];
        for (int i = 1; i < output1.length; i++) {
            String a = output1[i];
            String[] temp = a.split("\\|");
            string += temp[0].substring(temp[0].length() - 1);
        }
        String string2 = output1[output1.length - 1].split("\\|")[1];
        for (int i = output1.length - 2; i > output1.length - d - 3; i--) {
            String a = output1[i];
            String[] temp = a.split("\\|");
            string2 = temp[1].substring(0, 1) + string2;
        }
        for (String a : output1) {
            System.out.print(a + ", ");
        }
        System.out.println("");
        System.out.println(string + string2);

    }
}
