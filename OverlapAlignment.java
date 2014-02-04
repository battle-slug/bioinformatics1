/*In Chapter 4, we encountered the approach of overlapping reads to assemble a genome, a problem that 
was complicated by errors in reads. Aligning the ends of the hypothetical reads shown below offers 
a way to find overlaps between error-prone reads.

ATGCATGCCGG    
     TGCCGGAAAC

An overlap alignment of strings v = v1 ... vn and w = w1 ... wm is a global alignment of a suffix of v with 
a prefix of w. An optimal overlap alignment of strings v and w maximizes the global alignment score 
between an i-suffix of v and a j-prefix of w (i.e., between vi ... vn and w1 ... wj).

Overlap Alignment Problem: Construct a highest-scoring overlap alignment between two strings.
     Input: Two strings as well as a matrix score.
     Output: A highest-scoring overlap alignment between the two strings as defined by the scoring matrix
     score.
     
     CODE CHALLENGE: Solve the Overlap Alignment Problem.
     Input: Two strings v and w, each of length at most 1000.
     Output: The score of an optimal overlap alignment of v and w, followed by an alignment of a suffix v' of
     v and a prefix w' of w achieving this maximum score. Use an alignment score in which matches count
     +1 and both the mismatch and indel penalties are 2.

Sample Input:
     PAWHEAE
     HEAGAWGHEE

Sample Output:
     1
     HEAE
     HEAG
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class OverlapAlignment {
    private String firstString;
    private String secondString;
    private int[][] backtrack;
    private int[][] s;
    private final int SIGMA = -2;
    private final int matchPrize = 1;
    private String seq1;
    private String seq2;
    private int maxI;
    private int maxJ;
    private int maxScore;

    public OverlapAlignment(String string11, String string22) {
        firstString = string11;
        secondString = string22;
        LCS();
        findMaxScore();
        OutputLCS(backtrack, firstString, secondString, maxI, maxJ);
    }

    /*
     * Builds paths starting from the 0,0 to the right and down, counting score
     * of each cell basing on the score of previous cells
     */

    private void LCS() {
        backtrack = new int[firstString.length() + 1][secondString.length() + 1];
        s = new int[firstString.length() + 1][secondString.length() + 1];
        for (int i = 1; i <= firstString.length(); i++) {
            for (int j = 1; j <= secondString.length(); j++) {
                int diag = s[i - 1][j - 1]; // choose previous cell
                char char1 = firstString.charAt(i - 1);
                char char2 = secondString.charAt(j - 1);
                if (char1 == char2)
                    diag += matchPrize; // if match increase score
                else
                    diag += SIGMA; // penalty of mismatch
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
     * constructs alignment of 2 strings based on s matrix counted by LCS()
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

    private void findMaxScore() { // we need to find the max at the lowest row
                                  // as starting point for backtracking
        maxScore = Integer.MIN_VALUE;
        maxI = firstString.length();
        for (int j = 0; j < secondString.length(); j++) {
            if (s[firstString.length()][j] >= maxScore) {
                maxScore = s[firstString.length()][j];
                maxJ = j;
            }
        }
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
                "/Users/alex/Downloads/dataset_77_7-2.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        OverlapAlignment s = new OverlapAlignment(string1, string2);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string2());
        System.out.println(s.string1());
    }

}
