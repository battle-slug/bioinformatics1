import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class MultipleLongestCommonSubsequence {
    private String first;
    private String second;
    private String third;
    private int[][][] backtrack;
    private int[][][] s;
    private String seq1;
    private String seq2;
    private String seq3;

    MultipleLongestCommonSubsequence(String string11, String string22,
            String string33) {
        first = string11;
        second = string22;
        third = string33;
        LCS();
        output();
    }

    private void LCS() {
        backtrack = new int[first.length() + 1][second.length() + 1][third
                .length() + 1];
        s = new int[first.length() + 1][second.length() + 1][third.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++)
                backtrack[i][j][0] = 6;
            // s[i][0][0] = s[i-1][0][0]-1;

        }
        for (int i = 1; i <= first.length(); i++) {
            for (int k = 1; k <= third.length(); k++)
                backtrack[i][0][k] = 5;
            // s[i][0][0] = s[i-1][0][0]-1;

        }
        for (int i = 1; i <= first.length(); i++) {
            backtrack[i][0][0] = 4;
            // s[0][i][0] = s[0][i-1][0]-1;
        }
        for (int i = 1; i <= third.length(); i++) {
            backtrack[0][0][i] = 1;
            // s[0][0][i] = s[0][0][i-1]-1;
        }
        for (int i = 1; i <= third.length(); i++) {
            backtrack[0][0][i] = 1;
            // s[0][0][i] = s[0][0][i-1]-1;
        }
        for (int i = 1; i <= second.length(); i++) {
            backtrack[0][i][0] = 2;
            // s[0][0][i] = s[0][0][i-1]-1;
        }
        for (int i = 1; i <= second.length(); i++) {
            for (int k = 1; k <= third.length(); k++)
                backtrack[0][i][k] = 3;
            // s[i][0][0] = s[i-1][0][0]-1;

        }

        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                for (int k = 1; k <= third.length(); k++) {
                    int diag = s[i - 1][j - 1][k - 1];
                    char char1 = first.charAt(i - 1);
                    char char2 = second.charAt(j - 1);
                    char char3 = third.charAt(k - 1);
                    if (char1 == char2 && char1 == char3)
                        diag++;
                    int prev1 = s[i - 1][j][k];
                    int prev2 = s[i][j - 1][k];
                    int prev3 = s[i][j][k - 1];
                    int prev4 = s[i - 1][j - 1][k];
                    int prev5 = s[i - 1][j][k - 1];
                    int prev6 = s[i][j - 1][k - 1];
                    int[] directions = { diag, prev1, prev2, prev3, prev4,
                            prev5, prev6 }; // total number of directions from
                                            // the vertex inside the cube is 7
                    Arrays.sort(directions);
                    s[i][j][k] = directions[6];
                    if (s[i][j][k] == prev1)
                        backtrack[i][j][k] = 1;
                    else if (s[i][j][k] == prev2)
                        backtrack[i][j][k] = 2;
                    else if (s[i][j][k] == prev3)
                        backtrack[i][j][k] = 3;
                    else if (s[i][j][k] == prev4)
                        backtrack[i][j][k] = 4;
                    else if (s[i][j][k] == prev5)
                        backtrack[i][j][k] = 5;
                    else if (s[i][j][k] == prev6)
                        backtrack[i][j][k] = 6;
                    else if (s[i][j][k] == diag)
                        backtrack[i][j][k] = 7;
                }
            }
        }
    }

    private void output() {
        Stack<String> stackSeq1 = new Stack<String>();
        Stack<String> stackSeq2 = new Stack<String>();
        Stack<String> stackSeq3 = new Stack<String>();
        int i = first.length();
        int j = second.length();
        int k = third.length();
        while (i > 0 || j > 0 || k > 0) {
            if (backtrack[i][j][k] == 7) {
                stackSeq1.push(first.substring(i - 1, i));
                stackSeq2.push(second.substring(j - 1, j));
                stackSeq3.push(third.substring(k - 1, k));
                i--;
                j--;
                k--;
            } else if (backtrack[i][j][k] == 1) {
                stackSeq1.push(first.substring(i - 1, i));
                stackSeq2.push("-");
                stackSeq3.push("-");
                i--;
            } else if (backtrack[i][j][k] == 2) {
                stackSeq1.push("-");
                stackSeq2.push(second.substring(j - 1, j));
                stackSeq3.push("-");
                j--;
            } else if (backtrack[i][j][k] == 3) {
                stackSeq1.push("-");
                stackSeq2.push("-");
                stackSeq3.push(third.substring(k - 1, k));
                k--;

            } else if (backtrack[i][j][k] == 4) {
                stackSeq1.push(first.substring(i - 1, i));
                stackSeq2.push(second.substring(j - 1, j));
                stackSeq3.push("-");
                i--;
                j--;

            } else if (backtrack[i][j][k] == 5) {
                stackSeq1.push(first.substring(i - 1, i));
                stackSeq2.push("-");
                stackSeq3.push(third.substring(k - 1, k));
                i--;
                k--;

            } else if (backtrack[i][j][k] == 6) {
                stackSeq1.push("-");
                stackSeq2.push(second.substring(j - 1, j));
                stackSeq3.push(third.substring(k - 1, k));
                j--;
                k--;
            }
        }
        seq1 = "";
        seq2 = "";
        seq3 = "";

        while (!stackSeq1.isEmpty())
            seq1 += stackSeq1.pop();
        while (!stackSeq2.isEmpty())
            seq2 += stackSeq2.pop();
        while (!stackSeq3.isEmpty())
            seq3 += stackSeq3.pop();

    }

    public int score() {
        return s[first.length()][second.length()][third.length()];
    }

    public String string1() {
        return seq1;
    }

    public String string2() {
        return seq2;
    }

    public String string3() {
        return seq3;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_80_5-2.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        String string3 = sc.nextLine();
        sc.close();
        MultipleLongestCommonSubsequence s = new MultipleLongestCommonSubsequence(
                string1, string2, string3);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string1());
        System.out.println(s.string2());
        System.out.println(s.string3());

    }
}
