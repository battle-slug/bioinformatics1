/*
 * To limit the number of candidate peptides under consideration, we will replace List with 
 * Leaderboard, which holds the N highest scoring candidate peptides for further extension. 
 * At each step, we will expand all candidate peptides found in Leaderboard, then eliminate 
 * those peptides whose newly calculated scores are not high enough to keep them on the Leaderboard. 
 * This idea is similar to the notion of a "cut" in a golf tournament; after the cut, only the top N 
 * golfers are allowed to play in the next round, since they are the only players who have 
 * a reasonable chance of winning.

To be fair, a cut should include anyone who is tied with the Nth-place competitor. Thus, 
Leaderboard should be trimmed down to the "N highest-scoring peptides including ties", 
which may include more than N peptides. Given a list of peptides Leaderboard, a spectrum 
Spectrum, and an integer N, Cut(Leaderboard, Spectrum, N) returns the top N highest-scoring 
peptides in Leaderboard (including ties) with respect to Spectrum. We now introduce LEADERBOARDCYCLOPEPTIDESEQUENCING.

    LEADERBOARDCYCLOPEPTIDESEQUENCING(Spectrum, N)
        Leaderboard <- {0-peptide}
        LeaderPeptide <- 0-peptide
        while Leaderboard is non-empty
            Leaderboard <- Expand(Leaderboard)
            for each Peptide in Leaderboard
                if Mass(Peptide) = ParentMass(Spectrum)
                    if Score(Peptide, Spectrum) > Score(LeaderPeptide, Spectrum)
                        LeaderPeptide <- Peptide
                else if Mass(Peptide) > ParentMass(Spectrum)
                    remove Peptide from Leaderboard
            Leaderboard <- Cut(Leaderboard, Spectrum, N)
        output LeaderPeptide
CODE CHALLENGE: Implement LEADERBOARDCYCLOPEPTIDESEQUENCING.

Input: Integer N and a collection of integers Spectrum.

Output: LeaderPeptide after running LEADERBOARDCYCLOPEPTIDESEQUENCING(Spectrum, N).

Sample Input:
     10
     0 71 113 129 147 200 218 260 313 331 347 389 460

Sample Output:
     113-147-71-129
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;

public class LeaderBoadCycloPeptideSequencing {
    private IntegralMassTable tableOfMasses; // table of pairs AA - its mass
                                             // with some useful methods
    private int maxMass; // Stores the mass of the whole peptide
    private ArrayList<Integer> table; // stores Spectrum that we need to
                                      // sequence
    private Hashtable<Integer, Integer> hashTable; // stores Spectrum that we
                                                   // need to sequence for
                                                   // faster checking
    private int[] tableToArr;
    private int N;
    private int leaderScore;
    private String leaderPeptide;
    private String[] allAA;
    private ArrayList<String> allLeaders;

    public LeaderBoadCycloPeptideSequencing(int N, ArrayList<Integer> table1) {
        this.N = N;
        allLeaders = new ArrayList<String>();
        tableOfMasses = new IntegralMassTable();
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
        allAA = tableOfMasses.allAA();
        leaderPeptide = "";
        leaderScore = 0;
        ArrayList<Peptide> leaderBoard = new ArrayList<Peptide>();
        leaderBoard.add(new Peptide(0, ""));
        fill(leaderBoard);

    }

    private class Peptide implements Comparable<Peptide> {
        private int score;
        private String string;

        public Peptide(int score, String string) {
            this.score = score;
            this.string = string;
        }

        public String string() {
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
            for (String aa : allAA) {
                expand.add(new Peptide(score(leader.string() + aa), leader
                        .string() + aa));
            }
            toRemove.add(leader);
        }
        for (Peptide a : expand) {
            leaderBoard.add(a);
        }

        for (int i = 0; i < leaderBoard.size(); i++) {
            Peptide tempLeader = leaderBoard.get(i);
            int tempMass = tableOfMasses.massPeptide(tempLeader.string());

            if (tempMass == maxMass) {
                int tempScore = tempLeader.score();
                if (tempScore > leaderScore) {
                    leaderScore = tempScore;
                    leaderPeptide = tempLeader.string();
                }
            } else if (tempMass > maxMass) {
                toRemove.add(tempLeader);
            }
        }

        // System.out.println("toRemove " + toRemove.size());
        leaderBoard.removeAll(toRemove);
        if (leaderBoard.isEmpty())
            return;
        ArrayList<Peptide> newLNB = cut(leaderBoard);
        // System.out.println(newLNB);
        fill(newLNB);
    }

    public String out() {
        String temp = "";
        for (int q = 0; q < leaderPeptide.length() - 1; q++) {
            temp += tableOfMasses.massAA(leaderPeptide.substring(q, q + 1))
                    + "-";
        }
        temp += tableOfMasses.massAA(leaderPeptide.substring(
                leaderPeptide.length() - 1, leaderPeptide.length()));
        return temp;
    }

    public ArrayList<String> outAll() {
        ArrayList<String> out = new ArrayList<String>();
        for (String k : allLeaders) {
            String temp = "";
            for (int q = 0; q < k.length() - 1; q++) {
                temp += tableOfMasses.massAA(k.substring(q, q + 1)) + "-";
            }
            temp += tableOfMasses
                    .massAA(k.substring(k.length() - 1, k.length()));
            out.add(temp);
        }

        return out;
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

    private int score(String peptide) {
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
        return scores;

    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<Integer> table = new ArrayList<Integer>();

        In sc = new In("/Users/alex/Downloads/dataset_24_6.txt");
        Integer pep;
        int n = sc.readInt();
        while (!sc.isEmpty()) {
            pep = sc.readInt();
            table.add(pep);
        }
        sc.close();
        LeaderBoadCycloPeptideSequencing s = new LeaderBoadCycloPeptideSequencing(
                n, table);
        ArrayList<String> out = s.outAll();
        for (String a : out) {
            System.out.println(a);
        }

        // System.out.println(s.outAll());
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
    }
}
