/*
 * We previously defined Profile(Motifs) as the profile matrix constructed from a collection of k-mers Motifs in 
 * Dna. Now, given a collection of strings Dna and an arbitrary 4 x k matrix Profile, we define Motifs(Profile,Dna) 
 * as a collection of k-mers formed by the Profile-most probable k-mers in each sequence from Dna. For example, 
 * consider the following Profile and Dna:

                      A:  4/5  0    0  1/5               ttaccttaac
            Profile   C:   0  3/5  1/5  0          Dna   gatgtctgtc
                      G:  1/5 1/5  4/5  0                acggcgttag
                      T:   0  1/5   0  4/5               ccctaacgag
                                                         cgtcagaggt

Taking the Profile-most probable 4-mer from each row of Dna produces the following 4-mers (shown in red):

                                             ttACCTtaac
                                             gATGTctgtc
                       Motifs(Profile,Dna)   acgGCGTtag
                                             ccctaACGAg
                                             cgtcagAGGT
 * 
 * 
 * In general, we can begin from a collection of randomly chosen k-mers Motifs in Dna, construct Profile(Motifs), 
 * and use this profile to generate a new collection of k-mers:

Motifs(Profile(Motifs), Dna)

Why would we do this? Because the hope is that Motifs(Profile(Motifs), Dna) has a better score than the original 
collection of k-mers Motifs. We can then form the profile matrix of these k-mers, 
Profile(Motifs(Profile(Motifs),Dna)), and use it to form the most probable k-mers, 
Motifs(Profile(Motifs(Profile(Motifs), Dna)), Dna). We can continue to iterate...

...Motifs(Profile(Motifs(Profile(Motifs), Dna)), Dna)), Dna)...

...for as long as the score of the constructed motifs keeps improving, which is exactly what RANDOMIZEDMOTIFSEARCH does. 
To implement this algorithm, you will need to randomly select the initial collection of k-mers that form 
the motif matrix Motifs. To do so, you will need a random number generator (denoted Random(N)) that is 
equally likely to return any integer from 1 to N. You might like to think about this random number 
generator as an unbiased N-sided die.
 * 
 * 
 * RANDOMIZEDMOTIFSEARCH(Dna, k, t)
        randomly select k-mers Motifs = (Motif1, ..., Motift) in each string from Dna
        BestMotifs <- Motifs
        while forever
            Profile <- Profile(Motifs)
            Motifs <- Motifs(Profile, Dna)
            if Score(Motifs) < Score(BestMotifs)
                BestMotifs <- Motifs
            else
                output BestMotifs
                return
 * 
 * 
 * CODE CHALLENGE: Implement RANDOMIZEDMOTIFSEARCH.
     Input: Integers k and t, followed by a collection of strings Dna.
     Output: A collection BestMotifs resulting from running RANDOMIZEDMOTIFSEARCH(Dna, k, t) 1000 times.
     Remember to use pseudocounts!

Sample Input:
     8 5
     CGCCCCTCTCGGGGGTGTTCAGTAAACGGCCA
     GGGCGAGGTATGTGTAAGTGCCAAGGTGCCAG
     TAGTACCGAGACCGAAAGAAGTATACAGGCGT
     TAGATCAAGTTTCAGGTGCACGTCGGTGAACC
     AATCCACCAGCTCCACGTGCAATGTTGGCCTA

Sample Output:
     TCTCGGGG
     CCAAGGTG
     TACAGGCG
     TTCAGGTG
     TCCACGTG
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RandomizedMotifSearch {

    private ArrayList<String> Dna;
    private int leaderScore;
    private String[] kmers;
    private int k;
    private int t;
    private ArrayList<String[]> substrings;

    public RandomizedMotifSearch(int kk, int tt, ArrayList<String> Dna1) {
        this.Dna = Dna1;
        this.k = kk;
        this.t = tt;
        substrings = new ArrayList<String[]>();
        kmers = new String[t];
        for (String string : Dna) {
            Substrings subs = new Substrings(string, k);

            substrings.add(subs.subs());
        }
        leaderScore = Integer.MAX_VALUE;
        Random rndI = new Random();
        Random rndJ = new Random();
        for (int i = 0; i < 1000; i++) {

            String[] tempKmers1 = new String[t];
            for (int j = 0; j < kmers.length; j++) {
                tempKmers1[j] = substrings.get(rndI.nextInt(substrings.size()))[rndJ
                        .nextInt(substrings.get(0).length)];
            }
            int tempScore1 = scoreAgainstConsensus(tempKmers1);
            if (tempScore1 < leaderScore) {
                leaderScore = tempScore1;
                kmers = tempKmers1;
            }
            double[] newProfile = formProfile(tempKmers1);
            int localLeaderScore = Integer.MAX_VALUE;
            String[] localKmers = new String[t];
            String[] tempKmers2 = new String[t];
            while (true) {

                for (int g = 0; g < t; g++) {
                    ProfileMostProbableKmer newKmer = new ProfileMostProbableKmer(
                            Dna.get(g), k, newProfile);
                    tempKmers2[g] = newKmer.string();
                }
                int tempScore2 = scoreAgainstConsensus(tempKmers2);
                if (tempScore2 < localLeaderScore) {
                    localLeaderScore = tempScore2;
                    localKmers = tempKmers2;
                    newProfile = formProfile(tempKmers2);
                } else {
                    if (localLeaderScore < leaderScore) {
                        leaderScore = localLeaderScore;
                        kmers = localKmers;
                    }
                    break;
                }

            }

        }

    }

    private double[] formProfile(String[] kmer) {
        double[] profile = new double[4 * k];
        for (int i = 0; i < k; i++) {
            int[] ACGT = new int[4];
            for (int j = 0; j < kmer.length; j++) {
                if (kmer[j].charAt(i) == 'A')
                    ACGT[0]++;
                else if (kmer[j].charAt(i) == 'C')
                    ACGT[1]++;
                else if (kmer[j].charAt(i) == 'G')
                    ACGT[2]++;
                else if (kmer[j].charAt(i) == 'T')
                    ACGT[3]++;
            }

            for (int f = 0; f < 4; f++) { // implanting pseudocounts to
                                          // eliminate zero probabilities
                ACGT[f]++;
            }

            int sum = 0;
            for (int f = 0; f < 4; f++) {
                sum += ACGT[f];
            }
            for (int g = 0; g < 4; g++) {
                profile[4 * i + g] += (double) ACGT[g] / sum;
            }
        }
        return profile;
    }

    private int scoreAgainstConsensus(String[] kmers) {
        String consensus = findConsensus(kmers);

        int score = 0;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < kmers.length; j++) {
                if (kmers[j].charAt(i) != consensus.charAt(i))
                    score++;
            }
        }
        return score;
    }

    private String findConsensus(String[] kmers) {
        String consensus = "";
        for (int i = 0; i < k; i++) {
            int[] ACGT = new int[4];
            for (int j = 0; j < kmers.length; j++) {
                if (kmers[j].charAt(i) == 'A')
                    ACGT[0]++;
                else if (kmers[j].charAt(i) == 'C')
                    ACGT[1]++;
                else if (kmers[j].charAt(i) == 'G')
                    ACGT[2]++;
                else if (kmers[j].charAt(i) == 'T')
                    ACGT[3]++;
            }
            int tempI = 0;
            int tempMax = 0;
            for (int ll = 0; ll < ACGT.length; ll++) {
                if (tempMax < ACGT[ll]) {
                    tempMax = ACGT[ll];
                    tempI = ll;
                }
            }
            if (tempI == 0)
                consensus += "A";
            else if (tempI == 1)
                consensus += "C";
            else if (tempI == 2)
                consensus += "G";
            else if (tempI == 3)
                consensus += "T";
        }
        return consensus;
    }

    public String[] result() {
        System.out.println(leaderScore);
        return kmers;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_43_4-6.txt"));
        int k = sc.nextInt();
        int t = sc.nextInt();
        String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        RandomizedMotifSearch s = new RandomizedMotifSearch(k, t, Dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.result();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
