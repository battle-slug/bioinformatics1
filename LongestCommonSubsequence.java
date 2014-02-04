/*
 * CODE CHALLENGE: solve the Longest Common Subsequence Problem.
     Input: Two strings s and t.
     Output: A longest common subsequence of s and t.

Note: If more than one LCS exists, you may return any one.

Sample Input:
     AACCTTGG
     ACACTGTGA

Sample Output:
     AACTGG
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LongestCommonSubsequence {
    private String[][] backtrack;
    private int[][] s;
    private String seq;

    public LongestCommonSubsequence(String string11, String string22) {
        LCS(string11, string22);
        seq = "";
        OutputLCS(backtrack, string11, string11.length(), string22.length());
    }

    private void LCS(String string11, String string22) {
        backtrack = new String[string11.length() + 1][string22.length() + 1];
        s = new int[string11.length() + 1][string22.length() + 1];
        for (int i = 0; i <= string11.length(); i++) {
            s[i][0] = 0;
        }
        for (int j = 0; j <= string22.length(); j++) {
            s[0][j] = 0;
        }
        for (int i = 1; i <= string11.length(); i++) {
            for (int j = 1; j <= string22.length(); j++) {
                int diag = s[i - 1][j - 1];
                if (string11.charAt(i - 1) == string22.charAt(j - 1))
                    diag++;
                int tempMax = Math.max(s[i - 1][j], s[i][j - 1]);
                s[i][j] = Math.max(tempMax, diag);
                if (s[i][j] == s[i - 1][j])
                    backtrack[i][j] = "d";
                else if (s[i][j] == s[i][j - 1])
                    backtrack[i][j] = "r";
                else if (s[i][j] == s[i - 1][j - 1] + 1)
                    backtrack[i][j] = "\\";

            }
        }
    }

    private void OutputLCS(String[][] backtrack, String string11, int i, int j) {
        if (i == 0 || j == 0)
            return;
        if (backtrack[i][j].equals("d")) {
            OutputLCS(backtrack, string11, i - 1, j);
        } else if (backtrack[i][j].equals("r")) {
            OutputLCS(backtrack, string11, i, j - 1);
        } else if (backtrack[i][j].equals("\\")) {
            OutputLCS(backtrack, string11, i - 1, j - 1);
            seq += string11.charAt(i - 1);
        }
    }

    public String LCS() {
        return seq;
    }

    public Iterable<String> out() {
        return null;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();

        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_74_5.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        LongestCommonSubsequence s = new LongestCommonSubsequence(string1,
                string2);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.LCS());
    }
}
