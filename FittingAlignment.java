/* Say that we wish to compare the approximately 20,000 amino acid-long NRP 
synthetase from Bacillus brevis with the approximately 600 amino acid-long 
A-domain from Streptomyces roseosporus, the bacterium that produces the powerful 
antibiotic Daptomycin. We hope to find a local region of the longer protein sequence 
that has high similarity with all of the shorter sequence. Global alignment will not 
work because it tries to align all of v to all of w; local alignment will not work 
because it tries to align substrings of both v and w. Thus, we have a distinct 
alignment application called the Fitting Alignment Problem.

"Fitting" w to v requires finding a substring v' of v that maximizes an alignment score 
the global alignment score between v' and w among all substrings of v. For example, 
the best global, local, and fitting alignments of v = GTAGGCTTAAGGTTA and w = TAGATA 
are shown below (with mismatch and indel penalties equal to 1).

Global              Local               Fitting
GTAGGCTTAAGGTTA     GTAGGCTTAAGGTTA     GTAGGCTTAAGGTTA
-TAG----A---T-A      TAGATA              TAGA--TA
                      
Note that the optimal local alignment is not a valid fitting alignment. On the other hand, 
the score of the optimal global alignment (-3) is smaller than that of the best fitting alignment (+2).

Fitting Alignment Problem: Construct a highest-scoring fitting alignment between two strings.
     Input: Two strings as well as a matrix score.
     Output: A highest-scoring fitting alignment between the strings as defined by the scoring matrix score.
     
     CODE CHALLENGE: Solve the Fitting Alignment Problem.
     Input: Two nucleotide strings v and w, where v has length at most 1000 and w has length at most 100.
     Output: A highest-scoring fitting alignment between v and w. Use the simple scoring method in which
     matches count +1 and both the mismatch and indel penalties are 1.

Sample Input:
     GTAGGCTTAAGGTTA
     TAGATA

Sample Output:
     2
     TAGGCTTA
     TAGA--TA
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FittingAlignment {
    private String shortString;
    private String longString;
    private int[][] backtrack;
    private int[][] s;
    private final int SIGMA;
    private String seq1;
    private String seq2;
    private int maxI;
    private int maxJ;
    private int maxScore;

    public FittingAlignment(String string1, String string2, int sigma) {
        if (string1.length() > string2.length()) { // because what string is
                                                   // longer matters
            shortString = string2;
            longString = string1;
        } else {
            shortString = string1;
            longString = string2;
        }
        SIGMA = sigma;
        LCS();
        findMaxScore();
        OutputLCS(backtrack, longString, shortString, maxI, maxJ);
    }

    private void findMaxScore() { // we need to find the max at the rightest
                                  // column as starting point for backtracking
        maxScore = Integer.MIN_VALUE;
        maxJ = shortString.length();
        for (int i = 0; i < longString.length(); i++) {
            if (s[i][shortString.length()] > maxScore) {
                maxScore = s[i][shortString.length()];
                maxI = i;
            }
        }
    }

    /*
     * Builds paths starting from the 0,0 to the right and down, counting score
     * of each cell basing on the score of previous cells
     */

    private void LCS() {
        backtrack = new int[longString.length() + 1][shortString.length() + 1];
        s = new int[longString.length() + 1][shortString.length() + 1];
        for (int j = 1; j <= shortString.length(); j++) { // we need to fill the
                                                          // first string
                                                          // manually basing on
                                                          // the given penalty
                                                          // for indel
            backtrack[0][j] = 1;
            s[0][j] = s[0][j - 1] + SIGMA;
        }

        for (int i = 1; i <= longString.length(); i++) {
            for (int j = 1; j <= shortString.length(); j++) {
                int diag = s[i - 1][j - 1]; // choose previous cell
                char char1 = longString.charAt(i - 1);
                char char2 = shortString.charAt(j - 1);
                if (char1 == char2)
                    diag++; // if match increase score
                else
                    diag--; // penalty of -1 if mismatch
                int prev1 = s[i - 1][j] + SIGMA; // penalty for indel
                int prev2 = s[i][j - 1] + SIGMA;
                int tempMax = Math.max(prev1, prev2); // choosing max from 3
                                                      // different calculations
                                                      // of current cell: based
                                                      // on upper, diagonal, or
                                                      // down cell
                s[i][j] = Math.max(tempMax, diag); // and attaching max to the
                                                   // current cell
                if (s[i][j] == prev1)
                    backtrack[i][j] = 0; // means down - deletion
                else if (s[i][j] == prev2)
                    backtrack[i][j] = 1; // means right - insertion
                else
                    backtrack[i][j] = 2; // means diagonal - match or mismatch
            }
        }
    }

    /*
     * constructs alignment of 2 strings based on s matrix conted by LCS()
     */

    private void OutputLCS(int[][] backtrack, String string22, String string11,
            int i, int j) {
        Stack<String> stackSeq1 = new Stack<String>(); // we go back, so we need
                                                       // stacks to store
                                                       // strings to have them
                                                       // in normal order
                                                       // afterwards
        Stack<String> stackSeq2 = new Stack<String>();

        while (true) {
            if (i > 0 && j > 0) { // while we don't touch the walls or ceiling
                if (backtrack[i][j] == 0) {
                    stackSeq2.push(string22.substring(i - 1, i));
                    stackSeq1.push("-");
                    i--;
                } else if (backtrack[i][j] == 1) {
                    stackSeq2.push("-");
                    stackSeq1.push(string11.substring(j - 1, j));
                    j--;
                } else if (backtrack[i][j] == 2) {
                    stackSeq2.push(string22.substring(i - 1, i));
                    stackSeq1.push(string11.substring(j - 1, j));
                    i--;
                    j--;
                }
            } else if (i > 0 && j <= 0) { // if we touch left wall
                if (backtrack[i][j] == 0) {

                    stackSeq2.push(string22.substring(i - 1, i));
                    stackSeq1.push("-");
                    i--;
                } else if (backtrack[i][j] == 1) {
                    stackSeq2.push(string22.substring(i - 1, i));
                    stackSeq1.push("-");
                    i--;
                } else if (backtrack[i][j] == 2) {
                    stackSeq2.push(string22.substring(i - 1, i));
                    stackSeq1.push("-");
                    i--;
                }
            } else if (i <= 0 && j > 0) { // if we touch the ceiling
                if (backtrack[i][j] == 0) {

                    stackSeq2.push("-");
                    stackSeq1.push(string11.substring(j - 1, j));
                    j--;
                } else if (backtrack[i][j] == 1) {
                    stackSeq2.push("-");
                    stackSeq1.push(string11.substring(j - 1, j));
                    j--;
                } else if (backtrack[i][j] == 2) {
                    stackSeq2.push("-");
                    stackSeq1.push(string11.substring(j - 1, j));
                    j--;
                }
            }

            else if (i <= 0 && j <= 0) { // if we touch 0,0 - we are done
                break;
            }
            if (i == 0 && s[i][j - 1] == 0 && s[i][j] == 0)
                break;
            else if (j == 0 && s[i - 1][j] == 0 && s[i][j] == 0)
                break;
            else if (i != 0 && j != 0 && s[i][j - 1] == 0 && s[i - 1][j] == 0
                    && s[i][j] == 0)
                break;
        }
        seq1 = "";
        seq2 = "";
        while (!stackSeq1.isEmpty())
            seq1 += stackSeq1.pop(); // restore strings from stacks
        while (!stackSeq2.isEmpty())
            seq2 += stackSeq2.pop();

    }

    public int score() {
        return maxScore;
    }

    public String string1() {
        return seq1;
    }

    public String string2() {
        return seq2;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_77_5-2.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        int sigma = -1;
        sc.close();
        FittingAlignment s = new FittingAlignment(string1, string2, sigma);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string2());
        System.out.println(s.string1());
    }
}
