/*
In 1966, Vladimir Levenshtein introduced the notion of the edit distance between two 
strings as the minimum number of edit operations needed to transform one string into another. 
Here, an edit operation is the insertion, deletion, or substitution of a single symbol. 
For example, TGCATAT can be transformed into ATCCGAT with five edit operations, implying 
that the edit distance between these strings is at most 5.
Edit Distance Problem: Find the edit distance between two strings.
Input: Two strings.
Output: The edit distance between these strings.

CODE CHALLENGE: Solve the Edit Distance Problem.

Sample Input:
PLEASANTLY
MEANLY

Sample Output:
5

Actually, the edit distance problem is the global alignment problem with score of 0 for match, 
1 for mismatch and 1 for indel and you are trying to MINIMIZE the score.
You don't need to use scire matrix.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class EditDistance {
    private int[][] s;
    private final int SIGMA;
    private String string1;
    private String string2;

    public EditDistance(String string11, String string22, int sigma) {
        SIGMA = sigma;
        findDist(string11, string22);
        string1 = string11;
        string2 = string22;
    }

    private void findDist(String string11, String string22) {
        s = new int[string11.length() + 1][string22.length() + 1];
        for (int i = 1; i <= string11.length(); i++) {
            s[i][0] = s[i - 1][0] + SIGMA;
        }
        for (int j = 1; j <= string22.length(); j++) {
            s[0][j] = s[0][j - 1] + SIGMA;
        }
        for (int i = 1; i <= string11.length(); i++) {
            for (int j = 1; j <= string22.length(); j++) {
                int diag = s[i - 1][j - 1];

                char char1 = string11.charAt(i - 1);
                char char2 = string22.charAt(j - 1);
                if (char1 != char2)
                    diag++;
                int prev1 = s[i - 1][j] + SIGMA;
                int prev2 = s[i][j - 1] + SIGMA;
                int tempMin = Math.min(prev1, prev2);
                s[i][j] = Math.min(tempMin, diag);
            }
        }
    }

    public int score() {
        return s[string1.length()][string2.length()];
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_77_3.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        int sigma = 1;
        sc.close();
        EditDistance s = new EditDistance(string1, string2, sigma);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());

    }

}
