/*Let's formulate a computational problem to account for motifs occurring in multiple different strings. 
Given a collection of strings Dna and an integer d, a k-mer is a (k,d)-motif if it appears in every 
string from Dna with at most d mismatches. For example, the implanted 15-mer in the strings above 
represents a (15,4)-motif. Below we will discuss algorithms for finding elusive implanted (k, d)-motifs.

Implanted Motif Problem: Find all (k, d)-motifs in a collection of strings.
     Input: A collection of strings Dna, and integers k and d.
     Output: All (k, d)-motifs in Dna.

A simple approach for solving the Implanted Motif Problem is based on the observation that any 
(k, d)-motif must be at most d mismatches apart from some k-mer appearing in one of the strings of Dna. 
Therefore, we can generate all such k-mers and then check which of them are (k, d)-motifs.

    MOTIFENUMERATION(Dna, k, d)
        for each k-mer a in Dna
            for each k-mer a' differing from a by at most d mutations
                if a' appears in each string from Dna with at most d mutations
                    output a'


CODE CHALLENGE: Implement MOTIFENUMERATION (reproduced below).
     Input: Integers k and d, followed by a collection of strings Dna.
     Output: All (k, d)-motifs in Dna.
     
     MOTIFENUMERATION(Dna, k, d)
        for each k-mer a in Dna
            for each k-mer a' differing from a by at most d mutations
                if a' appears in each string from Dna with at most d mutations
                    output a'

Sample Input:
     3 1
     ATTTGGC
     TGCCTTA
     CGGTATC
     GAAAATT

Sample Output:
     ATA ATT GTT TTT
 *
 */

import java.util.ArrayList;
import java.util.Hashtable;

public class MotifEnumeration {
    private Hashtable<String, String> motifs;
    private ArrayList<String> Dna;
    private ArrayList<Hashtable<String, String>> allKmers;

    public MotifEnumeration(ArrayList<String> Dna1, int k, int d) {
        Dna = new ArrayList<String>();
        this.Dna = Dna1;
        ArrayList<String> allSubs = new ArrayList<String>();
        motifs = new Hashtable<String, String>();
        allKmers = new ArrayList<Hashtable<String, String>>(); // will store all
                                                               // possible
                                                               // variations of
                                                               // all k-mers for
                                                               // each string in
                                                               // Dna
        for (String string : Dna) {
            int len = string.length();
            Hashtable<String, String> temp = new Hashtable<String, String>();
            for (int i = 0; i < len - k + 1; i++) {
                String tempString = string.substring(i, i + k);
                AllKmersWithDmismatches kmers = new AllKmersWithDmismatches(
                        tempString, d); // generating all possible variations of
                                        // all k-mers for each string in Dna
                for (String a : kmers.out()) {
                    temp.put(a, a);
                }
            }
            allKmers.add(temp);
        }
        AllKmers allK = new AllKmers(k);

        for (String pattern : allK.resultIt()) {
            int count = 0;
            for (Hashtable<String, String> h : allKmers) {
                if (h.containsKey(pattern))
                    count++;
            }
            if (count == Dna.size())
                motifs.put(pattern, pattern);
        }
    }

    public Iterable<String> outAll() {
        return motifs.values();
    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();

        In in = new In("/Users/alex/Downloads/dataset_36_7.txt");
        // int k = in.readInt();
        // int d = in.readInt();
        while (in.hasNextLine()) {
            String string = in.readLine();
            Dna.add(string);
        }
        in.close();
        MotifEnumeration s = new MotifEnumeration(Dna, 5, 2);

        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");

        for (String a : s.outAll()) {
            System.out.print(a + " ");
        }
    }
}
