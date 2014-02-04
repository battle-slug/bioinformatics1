/*You should now be ready to modify the alignment graph to solve a generalized form of the alignment 
problem that takes a scoring matrix as input.

Global Alignment Problem: Find the highest-scoring alignment between two strings by using a scoring matrix.
     Input: Two strings as well as a matrix score.
     Output: An alignment of the strings whose alignment score (as defined by the scoring matrix score)
     is maximal over all alignments of the strings.

To solve the Global Alignment Problem, we still must find a longest path in the alignment graph after 
updating the edge weights to reflect the values in the scoring matrix. Recalling that deletions 
correspond to vertical edges (|), insertions correspond to horizontal edges (->), and matches/mismatches 
correspond to diagonal edges (\/\), we obtain the following recurrence for si, j:

CODE CHALLENGE: Solve the Global Alignment Problem.
     Input: Two protein strings written in the single-letter amino acid alphabet.
     Output: The maximum alignment score of these strings followed by an alignment achieving this
     maximum score. Use the BLOSUM62 scoring matrix and indel penalty sigma = 5.

Download BLOSUM62 scoring matrix

Sample Input:
     PLEASANTLY
     MEANLY

Sample Output:
     8
     PLEASANTLY
     -MEA--N-LY
     
     The whole idea is the same as for Longest Common Subsequence Problem,
     But we add penalties for horizontal and vertical edges instead of 0, and for each diagonal we add
     score according to the scoring matrix given separately.
     At the end we output both strings aligned together acc to the longest path.
     While walking through the path backward, we shouldn't stop facing the wall or the ceiling, but
     we have to continue gong till the (0,0)
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class GlobalAlignment {
    private int[][] backtrack;
    private int[][] s;
    private String seq1;
    private String seq2;
    private ReadScoringMatrix matrix;
    private final int SIGMA;
    private String string1;
    private String string2;

    public GlobalAlignment(String string11, String string22, int sigma,
            Scanner scMatrix) throws FileNotFoundException {
        SIGMA = sigma;
        matrix = new ReadScoringMatrix(scMatrix);
        LCS(string11, string22);
        string1 = string11;
        string2 = string22;
        seq1 = "";
        seq2 = "";
        OutputLCS(backtrack, string11, string22, string11.length(),
                string22.length());
    }

    private void LCS(String string11, String string22) {
        int[][] scoreMatrix = matrix.matrix();
        ArrayList<Character> order = matrix.header();
        backtrack = new int[string11.length() + 1][string22.length() + 1];
        s = new int[string11.length() + 1][string22.length() + 1];
        for (int i = 1; i <= string11.length(); i++) {
            s[i][0] = s[i - 1][0] + SIGMA;
        }
        for (int j = 1; j <= string22.length(); j++) {
            s[0][j] = s[0][j - 1] + SIGMA;
            backtrack[0][j] = 1;
        }
        for (int i = 1; i <= string11.length(); i++) {
            for (int j = 1; j <= string22.length(); j++) {
                int diag = s[i - 1][j - 1];
                char char1 = string11.charAt(i - 1);
                char char2 = string22.charAt(j - 1);
                int index1 = order.indexOf(char1);
                int index2 = order.indexOf(char2);
                int score = scoreMatrix[index1][index2];
                diag += score;
                int prev1 = s[i - 1][j] + SIGMA;
                int prev2 = s[i][j - 1] + SIGMA;

                int tempMax = Math.max(prev1, prev2);
                s[i][j] = Math.max(tempMax, diag);
                int prev11 = s[i - 1][j] + SIGMA;
                int prev22 = s[i][j - 1] + SIGMA;
                int diag2 = s[i - 1][j - 1] + score;

                if (s[i][j] == prev11)
                    backtrack[i][j] = 0;
                else if (s[i][j] == diag2)
                    backtrack[i][j] = 2;
                else if (s[i][j] == prev22)
                    backtrack[i][j] = 1;
            }
        }
    }

    private void OutputLCS(int[][] backtrack, String string22, String string11,
            int i, int j) {
        Stack<String> stackSeq1 = new Stack<String>();
        Stack<String> stackSeq2 = new Stack<String>();
        while (true) {
            if (i > 0 && j > 0) {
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
            } else if (i > 0 && j <= 0) {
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
            } else if (i <= 0 && j > 0) {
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
            } else if (i <= 0 && j <= 0) {
                break;
            }

        }
        while (!stackSeq1.isEmpty())
            seq1 += stackSeq1.pop();
        while (!stackSeq2.isEmpty())
            seq2 += stackSeq2.pop();

    }

    public int score() {
        return s[string1.length()][string2.length()];
    }

    public String string1() {
        return seq1;
    }

    public String string2() {
        return seq2;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner scMatrix = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/BLOSUM62.txt"));
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_79_14.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        int sigma = -5;
        sc.close();
        GlobalAlignment s = new GlobalAlignment(string1, string2, sigma,
                scMatrix);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string2());
        System.out.println(s.string1());

    }
}
