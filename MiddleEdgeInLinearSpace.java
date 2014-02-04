/*
Instead of asking you to implement a divide-and conquer algorithm based on finding the middle node, 
we will use a more elegant approach based on finding the middle edge, or the edge in an optimal 
alignment path starting at the middle node. Once we find the middle edge, we again know two 
rectangles through which the longest path must travel on either side of the middle edge. But 
now these two rectangles take up even less than half of the area of the alignment graph (see figure below).

Middle Edge in Linear Space Problem: Find a middle edge in the alignment graph in linear space.
     Input: Two strings and a matrix score.
     Output: A middle edge in the alignment graph of these strings (where the optimal path is defined by the
     scoring matrix score).

CODE CHALLENGE: Solve the Middle Edge in Linear Space Problem (for protein strings). Use the BLOSUM62 scoring matrix and 
a linear indel penalty equal to 5.
     Input: Two amino acid strings.
     Output: A middle edge in the alignment graph in the form "(i, j) (k, l)", where (i, j) connects to (k, l). 
     To compute scores, use the BLOSUM62 scoring matrix and a (linear) indel penalty equal to 5.

Download BLOSUM62 scoring matrix

Sample Input:
     PLEASANTLY
     MEASNLY

Sample Output:
     (4, 3) (5, 4)
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MiddleEdgeInLinearSpace {
    private String firstString;
    private String secondString;
    private ReadScoringMatrix scoreMatrix;
    private final int SIGMA = -5;
    private int[][] sourceToMiddle;
    private int[][] sinkToMiddle;
    protected int x1;
    protected int x2;
    protected int y1;
    protected int y2;
    protected int direction;
    private int maxScore;

    public MiddleEdgeInLinearSpace(String string11, String string22)
            throws FileNotFoundException {
        firstString = string11;
        secondString = string22;
        Scanner sc = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/BLOSUM62.txt"));
        scoreMatrix = new ReadScoringMatrix(sc);
        LCS();
    }

    // We do usual path search from the source, but finish it on the middle
    // column, not on the sink
    // We don't construct strings neither backtrack
    private void LCS() {
        int[][] previous = new int[firstString.length() + 1][secondString
                .length() + 1];
        int[][] scores = scoreMatrix.matrix();
        ArrayList<Character> order = scoreMatrix.header();
        sourceToMiddle = new int[firstString.length() + 1][secondString
                .length() + 1];
        sinkToMiddle = new int[firstString.length() + 1][secondString.length() + 1];
        int jMiddle = (secondString.length()) / 2;
        for (int i = 1; i <= firstString.length(); i++) {
            sourceToMiddle[i][0] = sourceToMiddle[i - 1][0] + SIGMA;
            sinkToMiddle[i][0] = sourceToMiddle[i - 1][0] + SIGMA;
        }
        for (int j = 1; j <= secondString.length(); j++) {
            sourceToMiddle[0][j] = sourceToMiddle[0][j - 1] + SIGMA;
            sinkToMiddle[0][j] = sourceToMiddle[0][j - 1] + SIGMA;
        }

        for (int i = 1; i <= firstString.length(); i++) {
            for (int j = 1; j <= jMiddle; j++) {
                int diag = sourceToMiddle[i - 1][j - 1];
                char char1 = firstString.charAt(i - 1);
                char char2 = secondString.charAt(j - 1);
                int index1 = order.indexOf(char1);
                int index2 = order.indexOf(char2);
                int score = scores[index1][index2];
                diag += score;
                int prev1 = sourceToMiddle[i - 1][j] + SIGMA;
                int prev2 = sourceToMiddle[i][j - 1] + SIGMA;
                int tempMax = Math.max(prev1, prev2);
                sourceToMiddle[i][j] = Math.max(tempMax, diag);
            }
        }
        /*
         * Then we do the same, but from the sink to the middle column. To do
         * that, we use reversed strings.
         */
        String rev1 = ""; // making reversed strings
        String rev2 = "";
        for (int i = firstString.length() - 1; i >= 0; i--) {
            rev1 += firstString.charAt(i);
        }
        for (int j = secondString.length() - 1; j >= 0; j--) {
            rev2 += secondString.charAt(j);
        }
        for (int i = 1; i <= firstString.length(); i++) {
            for (int j = 1; j <= jMiddle + 1; j++) {
                int diag = sinkToMiddle[i - 1][j - 1];
                char char1 = rev1.charAt(i - 1);
                char char2 = rev2.charAt(j - 1);
                int index1 = order.indexOf(char1);
                int index2 = order.indexOf(char2);
                int score = scores[index1][index2];
                diag += score;
                int prev1 = sinkToMiddle[i - 1][j] + SIGMA;
                int prev2 = sinkToMiddle[i][j - 1] + SIGMA;
                int tempMax = Math.max(prev1, prev2);
                sinkToMiddle[i][j] = Math.max(tempMax, diag);
                if (sinkToMiddle[i][j] == diag)
                    previous[i][j] = 2;
                else if (sinkToMiddle[i][j] == prev1)
                    previous[i][j] = 0;
                else if (sinkToMiddle[i][j] == prev2)
                    previous[i][j] = 1;
            }
        }

        /*
         * Now we need to find max sum from two resulting columns by adding
         * consistent figures: (4, middle) + (4, middle) etc. We need to adapt
         * the "sink-middle" part for correct coordinates alignment by using
         * special formulas to convert coordinates, because, we constructed this
         * part using sink as usual start in 0,0.
         */
        maxScore = Integer.MIN_VALUE + 100000; // we add 100000 because if we
                                               // substract anything from the
                                               // Integer.MIN_VALUE, we can get
                                               // the value close to
                                               // Integer.MAX_VALUE, which will
                                               // be inconsistent
        y1 = jMiddle; // this coordinate is always known
        for (int i = 0; i < firstString.length(); i++) {
            int tempMax = sourceToMiddle[i][jMiddle]
                    + sinkToMiddle[firstString.length() - i][secondString
                            .length() + 1 - jMiddle];
            if (tempMax > maxScore) {
                maxScore = tempMax;
                x1 = i;
            } else if (tempMax == maxScore) {
                if (previous[firstString.length() - x1][secondString.length()
                        - jMiddle] != 2
                        && previous[firstString.length() - i][secondString
                                .length() - jMiddle] == 2)
                    x1 = i;
            }
        }

        /*
         * We need to define previous node to get the edge, using backtracking
         * of the part "sink-middle"
         */
        if (previous[firstString.length() - x1][secondString.length() - jMiddle] == 2) {
            x2 = x1 + 1;
            y2 = jMiddle + 1;
            direction = 2; // diagonal
        } else if (previous[firstString.length() - x1][secondString.length()
                - jMiddle] == 0) {
            x2 = x1;
            y2 = jMiddle + 1;
            direction = 0; // horizontal
        } else {
            y2 = jMiddle;
            x2 = x1 + 1;
            direction = 1; // vertical
        }

    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_79_12-14.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        MiddleEdgeInLinearSpace s = new MiddleEdgeInLinearSpace(string1,
                string2);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println("(" + s.x1 + ", " + s.y1 + ")" + " (" + s.x2 + ", "
                + s.y2 + ")");

    }
}
