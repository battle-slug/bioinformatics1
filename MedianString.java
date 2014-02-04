//
//Given a k-mer Pattern and a set of strings Dna = {Dna[1], ... , Dna[t]}, we define
//
//d(Pattern,Dna)=SUM from i=1 to i=t of all d(Pattern,Dna[i])
//as the sum of distances between Pattern and all strings in Dna. For example, 
//for the following strings Dna, d(AAA, Dna) = 1 + 1 + 2 + 0 + 1 = 5:
//
//ttaccttAAc  1
//gAtAtctgtc  1
//Acggcgttcg  2
//ccctAAAgag  0
//cgtcAgAggt  1
//
//
//Our goal is to find a k-mer Pattern that minimizes d(Pattern, Dna) over 
//all k-mers Pattern, the same task that the Equivalent Motif Finding Problem 
//is trying to achieve. We call such a Pattern a median string for Dna.

//MEDIANSTRING(Dna, k)
//        BestPattern <- AAA...AA
//        for each k-mer Pattern from AAA...AA to TTT...TT
//            if d(Pattern, Dna) < d(BestPattern, Dna)
//                 BestPattern <- Pattern
//        output BestPattern
//

/* CODE CHALLENGE: Implement MEDIANSTRING.
 Input: An integer k, followed by a collection of strings Dna.
 Output: A k-mer Pattern that minimizes d(Pattern, Dna) among all k-mers Pattern. (If there are
 multiple such strings Pattern, then you may return any one.)

 Sample Input:
 3
 AAATTGACGCAT
 GACGACCACGTT
 CGTCAGCGCCTG
 GCTGAGCACCGG
 AGTACGGGACAG

 Sample Output:
 GAC
 */

import java.util.ArrayList;

public class MedianString {
    private final ArrayList<String> Dna;
    private final int k;
    private String median;
    private int leaderScore;

    public MedianString(ArrayList<String> Dna1, int k1) {
        long begin = System.currentTimeMillis();
        this.Dna = Dna1;
        this.k = k1;
        median = "";
        leaderScore = Integer.MAX_VALUE;
        AllKmers all = new AllKmers(k);
        long end1 = System.currentTimeMillis();
        System.out.println("Generating kmers took " + (end1 - begin) + "ms");
        long end2 = System.currentTimeMillis();
        for (String a : all.resultIt()) {
            int intermediatScore = 0;
            for (String b : Dna) {
                int tempScore = score(a, b);
                intermediatScore += tempScore;
            }
            if (intermediatScore <= leaderScore) {
                leaderScore = intermediatScore;
                median = a;
            }
        }
        long end3 = System.currentTimeMillis();
        System.out.println("analyzing took " + (end3 - end2) + "ms");
    }

    private int score(String pattern, String string) {
        int max = Integer.MAX_VALUE;
        for (int i = 0; i <= string.length() - pattern.length(); i++) {
            int temp = 0;
            for (int j = 0; j < pattern.length(); j++) {
                if (string.charAt(i + j) != pattern.charAt(j))
                    temp++;
            }
            if (temp < max)
                max = temp;
        }
        return max;
    }

    public String string() {
        return median;
    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();

        In in = new In("/Users/alex/Downloads/dataset_38_7.txt");
        // int k = in.readInt();
        // int d = in.readInt();
        while (in.hasNextLine()) {
            String string = in.readLine();
            Dna.add(string);
        }
        in.close();
        MedianString s = new MedianString(Dna, 10);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");

        System.out.println(s.string());
    }
}
