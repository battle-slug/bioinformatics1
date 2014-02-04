/*Instead of checking all peptides with a given mass, our new approach to solving the Cyclopeptide
 *To generalize the Cyclopeptide Sequencing Problem to handle "noisy" spectra having false and missing 
 *masses, we need to relax the requirement that a candidate peptide's theoretical spectrum must match 
 *the experimental spectrum exactly, and instead incorporate a scoring function that will select 
 *the peptide whose theoretical spectrum matches the given experimental spectrum the most closely. 
 *Given a cyclic peptide Peptide and a spectrum Spectrum, we define Score(Peptide, Spectrum) as 
 *the number of masses shared between Cyclospectrum(Peptide) and Spectrum. Recalling our example above: 
 *if Spectrum = {0, _99_, 113, 114, 128, 227, 257, _299_, 355, 356, 370, 371, 484}
 *then Score(NQEL, Spectrum) = 11. We now redefine the Cyclopeptide Sequencing Problem for the case of noisy spectra:
 *Cyclopeptide Sequencing Problem (for noisy spectra): Find a cyclic peptide having maximum score against an experimental spectrum.
 *
Given an experimental spectrum, we first compute the convolution of an experimental spectrum. 
We then select the M most frequent elements between 57 and 200 to form a putative alphabet 
of amino acid masses; in order to be fair, we should include the top M elements of the convolution 
"with ties". Finally, we run the algorithm LEADERBOARDCYCLOPEPTIDESEQUENCING, where the amino acid 
masses are restricted to this alphabet. We call this algorithm CONVOLUTIONCYCLOPEPTIDESEQUENCING.

CODE CHALLENGE: Implement CONVOLUTIONCYCLOPEPTIDESEQUENCING.

Input: An integer M, an integer N, and a collection of (possibly repeated) integers Spectrum.

Output: A cyclic peptide LeaderPeptide with amino acids taken only from the top M elements 
(and ties) of the convolution of Spectrum that fall between 57 and 200, and where the size 
of Leaderboard is restricted to the top N (and ties).


Sample Input:
     20
     60
     57 57 71 99 129 137 170 186 194 208 228 265 285 299 307 323 356 364 394 422 493

Sample Output:
     99-71-137-57-72-57
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;

public class LeaderBoadCycloPeptideSequencingConvolution {
    private int maxMass; // Stores the mass of the whole peptide
    private ArrayList<Integer> table; // stores Spectrum that we need to
                                      // sequence
    private Hashtable<Integer, Integer> hashTable; // stores Spectrum that we
                                                   // need to sequence for
                                                   // faster checking
    private int[] tableToArr;
    private int N;

    private int leaderScore;
    private ArrayList<Integer> leaderPeptide;
    private int[] allAA;
    private ArrayList<Peptide> allLeaders;

    public LeaderBoadCycloPeptideSequencingConvolution(int N, int M,
            ArrayList<Integer> table1) {
        this.N = N;
        allLeaders = new ArrayList<Peptide>();
        Collections.sort(table1);
        maxMass = table1.get(table1.size() - 1);
        this.table = (ArrayList<Integer>) table1.clone();
        hashTable = new Hashtable<Integer, Integer>();
        for (int i : table) {
            hashTable.put(i, i);
        }
        tableToArr = new int[table.size()];
        for (int i = 0; i < table.size(); i++) {
            tableToArr[i] = table.get(i);
        }
        Arrays.sort(tableToArr);
        allAA = alphabet(table1, M);
        leaderPeptide = new ArrayList<Integer>();
        leaderScore = 0;
        ArrayList<Peptide> leaderBoard = new ArrayList<Peptide>();
        leaderBoard.add(new Peptide(0, new ArrayList<Integer>()));
        fill(leaderBoard);

    }

    private int[] alphabet(ArrayList<Integer> table1, int M) {
        ArrayList<AA> alpha1 = new ArrayList<AA>();
        SpectralConvolution conv = new SpectralConvolution(table1);
        int[] convArr = conv.outAll();
        int count = 1;
        for (int i = 0; i < convArr.length; i += count) {
            int tempAA = convArr[i];
            if (tempAA >= 57 && tempAA < 200) {
                count = 1;
                while (tempAA == convArr[i + count]) {
                    count++;
                }
                alpha1.add(new AA(tempAA, count));
            }
        }
        Collections.sort(alpha1);
        ArrayList<AA> newalpha1 = new ArrayList<AA>();
        int i = 0;
        while (i < alpha1.size()
                && alpha1.get(i).occurs() >= alpha1.get(M - 1).occurs()) {
            newalpha1.add(alpha1.get(i));
            i++;
        }
        int[] alphaArr = new int[newalpha1.size()];
        for (int k = 0; k < newalpha1.size(); k++) {
            alphaArr[k] = newalpha1.get(k).mass();
        }
        return alphaArr;
    }

    private class AA implements Comparable<AA> {
        private int occurs;
        private int mass;

        public AA(int mass, int occurs) {
            this.occurs = occurs;
            this.mass = mass;
        }

        public int mass() {
            return mass;
        }

        public int occurs() {
            return occurs;
        }

        @Override
        public int compareTo(AA p1) {
            if (occurs() < p1.occurs())
                return 1;
            else if (occurs() > p1.occurs())
                return -1;
            else
                return 0;
        }

    }

    private class Peptide implements Comparable<Peptide> {
        private int score;
        private ArrayList<Integer> string;

        public Peptide(int score, ArrayList<Integer> string) {
            this.score = score;
            this.string = (ArrayList<Integer>) string.clone();
        }

        public ArrayList<Integer> string() {
            return string;
        }

        public int score() {
            return score;
        }

        @Override
        public int compareTo(Peptide p1) {
            if (score() < p1.score())
                return 1;
            else if (score() > p1.score())
                return -1;
            else
                return 0;
        }
    }

    private void fill(ArrayList<Peptide> leaderBoard) {
        if (leaderBoard.isEmpty())
            return;

        // System.out.println(leaderBoard.size() + " ");
        ArrayList<Peptide> expand = new ArrayList<Peptide>();
        ArrayList<Peptide> toRemove = new ArrayList<Peptide>();

        for (Peptide leader : leaderBoard) {
            for (int aa : allAA) {
                ArrayList<Integer> newString = (ArrayList<Integer>) leader
                        .string().clone();
                newString.add(aa);
                expand.add(new Peptide(score(newString), newString));
            }
            toRemove.add(leader);
        }
        for (Peptide a : expand) {
            leaderBoard.add(a);
        }

        for (int i = 0; i < leaderBoard.size(); i++) {
            Peptide tempLeader = leaderBoard.get(i);
            int tempMass = 0;
            for (int m : tempLeader.string()) {
                tempMass += m;
            }

            if (tempMass == maxMass) {
                int tempScore = tempLeader.score();

                allLeaders.add(tempLeader);
                if (tempScore > leaderScore) {

                    leaderScore = tempScore;
                    leaderPeptide = tempLeader.string();

                }
            } else if (tempMass > maxMass) {
                toRemove.add(tempLeader);
            }
        }

        leaderBoard.removeAll(toRemove);
        if (leaderBoard.isEmpty())
            return;
        ArrayList<Peptide> newLNB = cut(leaderBoard);
        fill(newLNB);
    }

    public String out() {
        String temp = "";
        for (int q = 0; q < leaderPeptide.size() - 1; q++) {
            temp += leaderPeptide.get(q) + "-";
        }
        temp += leaderPeptide.get(leaderPeptide.size() - 1);
        return temp;
    }

    public ArrayList<String> outAll() {
        ArrayList<String> all = new ArrayList<String>();
        for (Peptide a : allLeaders) {
            if (a.score() == leaderScore) {
                String temp = "";
                for (int q = 0; q < a.string().size() - 1; q++) {
                    temp += a.string().get(q) + "-";
                }
                temp += a.string().get(leaderPeptide.size() - 1);
                all.add(temp);
            }
        }
        return all;
    }

    private ArrayList<Peptide> cut(ArrayList<Peptide> leaderBoard) {
        if (leaderBoard.size() > N) {
            Collections.sort(leaderBoard);
            ArrayList<Peptide> newLeaderBoard = new ArrayList<Peptide>();
            int i = 0;
            while (i < leaderBoard.size()
                    && leaderBoard.get(i).score() >= leaderBoard.get(N - 1)
                            .score()) {
                newLeaderBoard.add(leaderBoard.get(i));
                i++;
            }
            return newLeaderBoard;
        } else
            return leaderBoard;
    }

    public int scores() {
        return leaderScore;
    }

    private int score(ArrayList<Integer> peptide) {
        PeptideTheoreticalSpectrum newSpec = new PeptideTheoreticalSpectrum(
                peptide);
        int[] specPeptide = newSpec.masses();
        int scores = 0;
        ArrayList<Integer> clonSpectrum = (ArrayList<Integer>) table.clone();
        for (int i : specPeptide) {
            if (clonSpectrum.contains(i)) {
                clonSpectrum.remove(clonSpectrum.indexOf(i));
                scores++;
            }
        }
        // System.out.println(peptide + " " +scores);
        return scores;

    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<Integer> table = new ArrayList<Integer>();

        In sc = new In("/Users/alex/Downloads/dataset_26_8-2.txt");
        Integer pep;
        int m = sc.readInt();
        int n = sc.readInt();
        while (!sc.isEmpty()) {
            pep = sc.readInt();
            table.add(pep);
        }
        sc.close();
        LeaderBoadCycloPeptideSequencingConvolution s = new LeaderBoadCycloPeptideSequencingConvolution(
                n, m, table);

        System.out.println(s.out() + " score " + s.scores());
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");

        for (String a : s.outAll()) {
            System.out.println(a + " ");
        }
    }
}
