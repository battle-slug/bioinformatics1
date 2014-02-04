import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/*To describe how GIBBSSAMPLER updates Motifs, we will need a slightly more advanced random 
 number generator. Given a probability distribution (p1, ..., pn), this random number generator, 
 denoted Random(p1, ..., pn), models an n-sided biased die and returns integer i with probability pi. 
 For example, the standard 6-sided fair die represents the random number generator 
 Random(1/6, 1/6, 1/6, 1/6, 1/6, 1/6), whereas a biased die might represent the random number 
 generator Random(0.1, 0.2, 0.3, 0.05, 0.1, 0.25). GIBBSSAMPLER further generalizes the random 
 number generator by using the function Random(p1, ..., pn) defined for any set of non-negative numbers, 
 i.e., not necessarily satisfying the condition that the pi sum to 1. If the pi sum to some
 C>0 instead, then Random(p1, ..., pn) is defined as Random(p1/C, ..., pn/C), where (p1/C, ..., pn/C) 
 is the probability distribution. For example, for (0.1, 0.2, 0.3) with 0.1 + 0.2 + 0.3 = 0.6:

 Random(0.1, 0.2, 0.3) = Random(0.1/0.6, 0.2/0.6, 0.3/0.6) = Random(1/6, 1/3, 1/2)

 We have previously defined the notion of a Profile-most probable k-mer in a string. 
 We now define a Profile-randomly generated k-mer in a string Text. For each k-mer Pattern in Text, 
 compute Pr(Pattern | Profile), resulting in n = |Text| - k + 1 probabilities (p1, ..., pn). 
 These probabilities do not necessarily sum to 1, but we can still form a random number generator 
 based on them. GIBBSSAMPLER uses this random number generator to randomly select a Profile-randomly 
 generated k-mer at each step. If the die rolls the number i, we define the Profile-randomly generated
 k-mer as the i-th k-mer in Text. While the pseudocode below repeats this procedure a fixed number 
 of times (N), in practice GIBBSSAMPLER depends on various stopping rules that are beyond the scope of this chapter.

 GIBBSSAMPLER(Dna, k, t, N)
 randomly select k-mers Motifs = (Motif1, ..., Motift) in each string from Dna
 BestMotifs <- Motifs
 for i from 1 to N
 i <- Random(t)
 construct profile matrix Profile from all strings in Motifs except for Motifi
 Motifi <- Profile-randomly generated k-mer in the i-th sequence
 if Score(Motifs) < Score(BestMotifs)
 BestMotifs <- Motifs
 output BestMotifs

 CODE CHALLENGE: Implement GIBBSSAMPLER.
 Input: Integers k, t, and N, followed by a collection of strings Dna.
 Output: The strings BestMotifs resulting from running GIBBSSAMPLER(Dna, k, t, N) with
 20 random starts. Remember to use pseudocounts!

 Sample Input:
 8 5 100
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

 DOESN'T WORK CORRECTLY!!!!
 */

public class GibbsSampler {
    private ArrayList<String> Dna;
    private int leaderScore;
    private String[] kmers;
    private int k;
    private int t;
    private int N;
    private ArrayList<String[]> substrings;

    public GibbsSampler(int kk, int tt, int NN, ArrayList<String> Dna1) {
        this.Dna = Dna1;
        this.k = kk;
        this.t = tt;
        this.N = NN;
        substrings = new ArrayList<String[]>();
        kmers = new String[t];
        for (String string : Dna) {
            Substrings subs = new Substrings(string, k);

            substrings.add(subs.subs());
        }
        leaderScore = Integer.MAX_VALUE;
        Random rnd = new Random();
        for (int w = 0; w < 20; w++) {
            String[] kmersNew = new String[t];
            for (int j = 0; j < t; j++) {
                kmersNew[j] = substrings.get(j)[rnd
                        .nextInt(substrings.get(0).length)];
            }
            int localScore = scoreAgainstConsensus(kmersNew);
            if (localScore < leaderScore) {
                leaderScore = localScore;
                kmers = kmersNew;
            }

            // String[] tempKmers = kmersNew;
            for (int i = 0; i < N; i++) {
                int dnaNumber = rnd.nextInt(t);
                String newKmer = rndKmer(dnaNumber);

                kmersNew[dnaNumber] = newKmer;
                int tempScore = scoreAgainstConsensus(kmersNew);
                if (tempScore < leaderScore) {
                    leaderScore = tempScore;
                    kmers = kmersNew;
                }
            }

        }

    }

    private String findConsensus(String[] kmers1) {
        String consensus = "";
        for (int i = 0; i < k; i++) {
            int[] ACGT = new int[4];
            for (int j = 0; j < kmers1.length; j++) {
                if (kmers1[j].charAt(i) == 'A')
                    ACGT[0]++;
                else if (kmers1[j].charAt(i) == 'C')
                    ACGT[1]++;
                else if (kmers1[j].charAt(i) == 'G')
                    ACGT[2]++;
                else if (kmers1[j].charAt(i) == 'T')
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

    private int scoreAgainstConsensus(String[] kmers1) {
        String consensus = findConsensus(kmers1);

        int score = 0;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < kmers1.length; j++) {
                if (kmers1[j].charAt(i) != consensus.charAt(i))
                    score++;
            }
        }
        return score;
    }

    public String rndKmer(int dnaNumber) {
        String kmer = "";
        String[] tempKmers = new String[kmers.length - 1];
        for (int q = 0; q < dnaNumber; q++) {
            tempKmers[q] = kmers[q];
        }
        for (int q = dnaNumber + 1; q < kmers.length; q++) {
            tempKmers[q - 1] = kmers[q];
        }
        double[] newProfile = formProfile(tempKmers);
        ProfileMostProbableKmer newSet = new ProfileMostProbableKmer(
                Dna.get(dnaNumber), k, newProfile);
        // System.out.println("leaderScore "+ newSet.score());
        double[] probs = newSet.allProbs();
        for (int q = 1; q < newSet.allProbs().length; q++) {
            probs[q] = probs[q] + probs[q - 1];
        }
        // double sum = 0;
        // for (int q = 0; q < newSet.allProbs().length; q++) {
        // sum += probs[q];
        // }
        // for (int q = 0; q < newSet.allProbs().length; q++) {
        // probs[q] = probs[q]/sum;
        // }

        double maxProb = probs[probs.length - 1];
        // System.out.println("maxProb "+ maxProb);
        Random rnd = new Random();
        double newKmerProb = rnd.nextDouble() * maxProb;
        for (int q = 1; q < probs.length; q++) {
            if (probs[q] > newKmerProb) {
                kmer = newSet.allKmers()[q];
                break;
            }
            // if (kmer.equals("")) kmer = newSet.allKmers()[probs.length-1];
        }
        return kmer;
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

    public String[] result() {
        System.out.println(leaderScore);
        return kmers;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_41_4.txt"));
        int k = sc.nextInt();
        int t = sc.nextInt();
        int N = sc.nextInt();
        String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        GibbsSampler s = new GibbsSampler(k, t, N, Dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.result();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
