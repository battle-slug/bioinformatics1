/* In our previously defined linear scoring model, if SIGMA is the penalty for 
the insertion or deletion of a single symbol, then SIGMA * k is the penalty for 
the insertion or deletion of an interval of k symbols. This cost model 
unfortunately results in inadequate scoring for biological sequences. 
Mutations are often caused by errors in DNA replication that insert or 
delete an entire interval of k nucleotides as a single event instead of 
as k independent insertions or deletions. Thus, penalizing such an indel 
by SIGMA * k represents an excessive penalty. For a simple example, the 
alignment on the right is more biologically adequate than the alignment 
on the left, but they would currently receive the same score.


GATCCAG          GATCCAG
GA-C-AG          GA--CAG

A gap is a contiguous sequence of spaces in a row of an alignment. One way to 
score gaps more appropriately is to define an affine penalty for a gap of 
length k as SIGMA + EPSILON * (k - 1), where SIGMA is the gap opening penalty, assessed 
to the first symbol in the gap, and EPSILON is the gap extension penalty, assessed 
for each additional symbol in the gap. We typically select EPSILON to be smaller 
than SIGMA so that the affine penalty for a gap of length k is smaller than the 
penalty for k independent single-nucleotide indels (SIGMA * k). For example, 
if SIGMA = 5 and EPSILON = 1, then the alignment on the left above is penalized 2SIGMA = 10, 
whereas the alignment on the right above is penalized only SIGMA + EPSILON = 6.

Alignment with Affine Gap Penalties Problem: Construct a highest-scoring global 
alignment between two strings (with affine penalties).
     Input: Two strings, a matrix score, and numbers SIGMA and EPSILON.
     Output: A highest scoring global alignment between these strings, as defined by the scoring matrix
     score and by the gap opening and extension penalties SIGMA and EPSILOn.

CODE CHALLENGE: Solve the Alignment with Affine Gap Penalties Problem.
     Input: Two amino acid strings v and w (each of length at most 100).
     Output: The maximum alignment score between v and w, followed by an alignment of v and w
     achieving this maximum score. Use the BLOSUM62 scoring matrix, a gap opening penalty of 11, and
     a gap extension penalty of 1.



Sample Input:
     PRTEINS
     PRTWPSEIN

Sample Output:
     8
     PRT---EINS
     PRTWPSEIN-
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class AlignmentWithAffineGapPenalties {
    private String firstString;
    private String secondString;
    private String[][] backtrackMiddle;
    private String[][] backtrackUpper;
    private String[][] backtrackLower;
    private int[][] sMiddle;
    private int[][] sUpper;
    private int[][] sLower;
    private final int GAP_OPENING = -11;
    private final int GAP_EXTENSION = -1;
    private String seq1;
    private String seq2;
    private int maxScore;
    private ReadScoringMatrix scoreMatrix;

    public AlignmentWithAffineGapPenalties(String string11, String string22)
            throws FileNotFoundException {
        firstString = string11;
        secondString = string22;
        Scanner sc = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/BLOSUM62.txt"));
        scoreMatrix = new ReadScoringMatrix(sc);
        LCS();
        OutputLCS();
    }

    /*
     * Builds paths starting from the 0,0 to the right and down, counting score
     * of each cell basing on the score of previous cells 'v', '.v' for 'down'
     * within lower and jump from middle to lower '>', '.>' for 'right' within
     * upper and jump from middle to upper '\' for diagonal movement within
     * middle 'v.', '>.' for return from lower to middle and for return from
     * upper to middle
     * 
     * For initial values, the middle matrix starts with 0 in (0,0) and the rest
     * of the top row is filled by the affine gap penalty SIGMA + EPSILON * (j -
     * 1) while the rest of the left column is filled similarly SIGMA + EPSILON
     * * (i - 1). So top row in our case is 0,-11,-12,-13....
     * 
     * Almost the same for upper and lower -- but wait, you can never land in
     * the top row of the lower matrix from the middle (because you always move
     * down one row). So you cannot consider lower i-1,j when finding a score
     * for lower i,j if i=1. Avoid that by setting the initial values of the top
     * row of lower to negative infinity, (or by adding a conditional to not
     * check lower i-1,j if i==1). Then the same idea for the left column of
     * upper.
     */

    private void LCS() {
        int[][] scores = scoreMatrix.matrix();
        ArrayList<Character> order = scoreMatrix.header();
        backtrackMiddle = new String[firstString.length() + 1][secondString
                .length() + 1];
        backtrackUpper = new String[firstString.length() + 1][secondString
                .length() + 1];
        backtrackLower = new String[firstString.length() + 1][secondString
                .length() + 1];
        sMiddle = new int[firstString.length() + 1][secondString.length() + 1];
        sUpper = new int[firstString.length() + 1][secondString.length() + 1];
        sLower = new int[firstString.length() + 1][secondString.length() + 1];
        for (int i = 1; i <= firstString.length(); i++) {
            sMiddle[i][0] = GAP_OPENING + GAP_EXTENSION * (i - 1);
            sUpper[i][0] = Integer.MIN_VALUE + 100000;
            sLower[i][0] = GAP_OPENING + GAP_EXTENSION * (i - 1);
        }
        for (int j = 1; j <= secondString.length(); j++) {
            sMiddle[0][j] = GAP_OPENING + GAP_EXTENSION * (j - 1);
            sLower[0][j] = Integer.MIN_VALUE + 100000;
            sUpper[0][j] = GAP_OPENING + GAP_EXTENSION * (j - 1);
        }
        sLower[0][0] = Integer.MIN_VALUE + 100000;

        for (int i = 1; i <= firstString.length(); i++) {
            for (int j = 1; j <= secondString.length(); j++) {
                sLower[i][j] = Math.max((sLower[i - 1][j] + GAP_EXTENSION),
                        (sMiddle[i - 1][j] + GAP_OPENING));
                if (sLower[i][j] == sLower[i - 1][j] + GAP_EXTENSION)
                    backtrackLower[i][j] = "v";
                else if (sLower[i][j] == sMiddle[i - 1][j] + GAP_OPENING)
                    backtrackLower[i][j] = ".v";
                sUpper[i][j] = Math.max((sUpper[i][j - 1] + GAP_EXTENSION),
                        (sMiddle[i][j - 1] + GAP_OPENING));
                if (sUpper[i][j] == sUpper[i][j - 1] + GAP_EXTENSION)
                    backtrackUpper[i][j] = ">";
                else if (sUpper[i][j] == sMiddle[i][j - 1] + GAP_OPENING)
                    backtrackUpper[i][j] = ".>";
                int tempMax = Math.max(sLower[i][j], sUpper[i][j]);
                char char1 = firstString.charAt(i - 1);
                char char2 = secondString.charAt(j - 1);
                int index1 = order.indexOf(char1);
                int index2 = order.indexOf(char2);
                int score = scores[index1][index2];
                sMiddle[i][j] = Math.max(tempMax,
                        (sMiddle[i - 1][j - 1] + score));
                if (sMiddle[i][j] == sLower[i][j])
                    backtrackMiddle[i][j] = "v.";
                else if (sMiddle[i][j] == sMiddle[i - 1][j - 1] + score)
                    backtrackMiddle[i][j] = "\\";
                else if (sMiddle[i][j] == sUpper[i][j])
                    backtrackMiddle[i][j] = ">.";
            }
        }
    }

    /*
     * constructs alignment of 2 strings based on s matrix counted by LCS()
     * Start at the maximum place of all three matrices, moving then beetweenn
     * them
     * 
     * you see a '\' so output the chars 'G' and goto middle-(6, 4) you see a
     * '\' so output the chars 'A' and goto middle-(5, 3) you see a '\' so
     * output the chars 'C' and goto middle-(4, 2) you see a 'v.' so do nothing
     * and goto (4, 2) in the lower matrix you see a 'v' so output a '-' and
     * goto lower-(3, 2) you see a '.v' so output a '-' and goto middle-(2, 2)
     * you see a '\' so output the chars 'A' and go to middle-(1, 1) you see a
     * '\' so output the chars 'G' and go to middle-(0, 0) which is the end and
     * so stop!
     * 
     * putting the output in correct order we get
     * 
     * GATCCAG GA--CAG
     */

    private void OutputLCS() {
        Stack<String> stackSeq1 = new Stack<String>(); // we go back, so we need
                                                       // stacks to store
                                                       // strings to have them
                                                       // in normal order
                                                       // afterwards
        Stack<String> stackSeq2 = new Stack<String>();
        String[][] currentMatrix;
        if (sLower[firstString.length()][secondString.length()] > sUpper[firstString
                .length()][secondString.length()]) {
            maxScore = sLower[firstString.length()][secondString.length()];
            currentMatrix = backtrackLower;
        } else {
            maxScore = sUpper[firstString.length()][secondString.length()];
            currentMatrix = backtrackUpper;
        }
        if (sMiddle[firstString.length()][secondString.length()] > maxScore) {
            maxScore = sMiddle[firstString.length()][secondString.length()];
            currentMatrix = backtrackMiddle;
        }
        int i = firstString.length();
        int j = secondString.length();

        while (i != 0 || j != 0) {
            if (currentMatrix[i][j].equals("\\")) {
                stackSeq1.push(firstString.substring(i - 1, i));
                stackSeq2.push(secondString.substring(j - 1, j));
                i--;
                j--;
            } else if (currentMatrix[i][j].equals("v.")) {
                currentMatrix = backtrackLower;
                continue;
            } else if (currentMatrix[i][j].equals("v")) {
                stackSeq1.push(firstString.substring(i - 1, i));
                stackSeq2.push("-");
                i--;
            } else if (currentMatrix[i][j].equals(".v")) {
                stackSeq1.push(firstString.substring(i - 1, i));
                stackSeq2.push("-");
                i--;
                currentMatrix = backtrackMiddle;
            } else if (currentMatrix[i][j].equals(">.")) {
                currentMatrix = backtrackUpper;
                continue;
            } else if (currentMatrix[i][j].equals(">")) {
                stackSeq1.push("-");
                stackSeq2.push(secondString.substring(j - 1, j));
                j--;
            } else if (currentMatrix[i][j].equals(".>")) {
                stackSeq1.push("-");
                stackSeq2.push(secondString.substring(j - 1, j));
                j--;
                currentMatrix = backtrackMiddle;
            }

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
                "/Users/alex/Downloads/dataset_78_8.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        AlignmentWithAffineGapPenalties s = new AlignmentWithAffineGapPenalties(
                string1, string2);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string1());
        System.out.println(s.string2());

    }
}
