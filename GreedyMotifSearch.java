import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//
//
//GREEDYMOTIFSEARCH(Dna, k,t)
//form a set of k-mers BestMotifs by selecting 1st k-mers in each string from Dna
//for each k-mer Motif in the 1st string from Dna
//    Motif1 <- Motif
//    for i = 2 to t
//        form Profile from motifs Motif1, ..., Motifi - 1
//        Motifi <- Profile-most probable k-mer in the i-th string in Dna
//    Motifs <- (Motif1, ..., Motift)
//    if Score(Motifs) < Score(BestMotifs)
//        BestMotifs <- Motifs
//output BestMotifs
//
//The greedy motif search algorithm iteratively finds k-mers in the 1st, string from Dna, 2nd string from Dna, 
//3rd string from Dna, etc. After finding i - 1 k-mers Motifs in the first i - 1 strings of Dna, 
//this algorithm constructs Profile(Motifs) and selects the Profile-most probable k-mer from the 
//i-th string based on this profile matix (ties are broken arbitrarily).
//
//To form the initial motif matrix BestMotifs, the algorithm starts by selecting arbitrary k-mers 
//in each string from Dna
//CODE CHALLENGE: Implement GREEDYMOTIFSEARCH.
//
//Input: Integers k and t, followed by a collection of strings Dna.
//
//Output: A collection of strings BestMotifs resulting from applying GREEDYMOTIFSEARCH(Dna,k,t). 
//If at any step you find more than one Profile-most probable k-mer in a given string, use the one occurring first.
//
//Sample Input:
//     3 5
//     GGCGTTCAGGCA
//     AAGAATCAGTCA
//     CAAGGAGTTCGC
//     CACGTCAATCAC
//     CAATAATATTCG
//
//Sample Output:
//     CAG
//     CAG
//     CAA
//     CAA
//     CAA
// UPDATE: below code contains pseudocounts, e.g. no zeros in profiles, so potential winners aren't eliminated on first steps.

public class GreedyMotifSearch {
    private ArrayList<String> Dna;
    private int leaderScore;
    private String[] kmers;
    private int k;
    private int t;

    public GreedyMotifSearch(int kk, int tt, ArrayList<String> Dna1) {
        this.Dna = Dna1;
        this.k = kk;
        this.t = tt;
        kmers = new String[Dna.size()];
        for (int i = 0; i < Dna.size(); i++) {
            kmers[i] = Dna.get(i).substring(0, k);
        }
        String consensus = findConsensus(kmers);
        leaderScore = scoreAgainstConsensus(kmers, consensus);
        String firstString = Dna.get(0);
        for (int i = 0; i <= firstString.length() - k; i++) {
            String kmer = firstString.substring(i, i + k);
            ArrayList<String> newKmers = new ArrayList<String>();
            // System.out.println(kmer);
            newKmers.add(kmer);
            String[] newSet = put(newKmers, 1).toArray(new String[t]);
            int newScore = scoreAgainstConsensus(newSet);
            // for (String a: newSet) {
            // System.out.print(a + " ");
            // }
            // System.out.println(newScore);
            if (newScore < leaderScore) {
                leaderScore = newScore;
                kmers = newSet;
            }

        }

    }

    private ArrayList<String> put(ArrayList<String> kmers, int number) {
        if (number < t) {

            double[] newProfile = formProfile(kmers.toArray(new String[kmers
                    .size()]));
            ProfileMostProbableKmer newK = new ProfileMostProbableKmer(
                    Dna.get(number), k, newProfile);
            String kmer = newK.string();
            kmers.add(kmer);
            // for (String a: kmers) {
            // System.out.print(a + " ");
            // }
            // System.out.println("");
            put(kmers, number + 1);
        }
        return kmers;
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

    private int scoreAgainstConsensus(String[] kmers, String consensus) {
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
        return kmers;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_40_9.txt"));
        int k = sc.nextInt();
        int t = sc.nextInt();
        String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        GreedyMotifSearch s = new GreedyMotifSearch(k, t, Dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.result();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
