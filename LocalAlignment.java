/*
Analysis of homeobox genes offers an example of a problem for which global alignment may fail 
to reveal biologically relevant similarities. These genes regulate embryonic development and 
are present in a large variety of species, from flies to humans. Homeobox genes are long, and 
they differ greatly between species, but an approximately 60 amino acid-long region in each 
gene, called the homeodomain, is highly conserved. For instance, consider the mouse and human 
homeodomains below.

Mouse
...ARRSRTHFTKFQTDILIEAFEKNRFPGIVTREKLAQQTGIPESRIHIWFQNRRARHPDGP...
...ARQKQTFITWTQKNRLVQAFERNPFPDTATRKKLAEQTGLQESRIQMWFQKQRSLYLKKS...
Human

The immediate question is how to find this conserved segment within the much longer genes and 
ignore the flanking areas, which exhibit little similarity. Global alignment seeks similarities 
between two strings across their entire length; however, when searching for homeodomains, we 
        are looking for smaller, local regions of similarity and do not need to align the entire 
        strings. For example, the global alignment between the two sequences below has 21 matches 
        and 21 indels, resulting in the score 21 - 21 = 2 (if sigma = mu = 1).

GCC-C-AGT--TATGT-CAGGGGGCACG--A-GCATGCACA-
GCCGCC-GTCGT-T-TTCAG----CA-GTTATG--T-CAGAT
However, these sequences can be aligned differently (with 17 matches and 30 indels) based on the 
shared substring CAGTTATGTCAG:

---G----C-----C--CAGTTATGTCAGGGGGCACGAGCATGCACA
GCCGCCGTCGTTTTCAGCAGTTATGTCAG-----A------T-----
This alignment has fewer matches and a lower score of 17 - 30 = -13, even though the highlighted 
part of the alignment contributes a score of +12, and we know that two strings sharing a length 
12 substring is no statistical accident.
When biologically significant similarities are present in some parts of sequences v and w and 
absent from others, biologists attempt to ignore global alignment and instead align substrings 
of v and w, which yields a local alignment of the two strings. The problem of finding substrings 
v' and w' that maximize the global alignment score over all substrings of v and w is called the 
Local Alignment Problem.

Local Alignment Problem: Find the highest-scoring local alignment between two strings.
     Input: Strings v and w as well as a matrix score.
     Output: Substrings of v and w whose global alignment score (as defined by score) is maximal 
     among all
     global alignments of all substrings of v and w.

The straightforward way to solve the Local Alignment Problem is to find the longest path connecting 
every pair of nodes in the alignment graph (rather than just those connecting the source and sink, 
        as in the Global Alignment Problem), and then to select the path having maximum weight over 
        all these longest paths.

For a faster approach, imagine a "free taxi ride" from the source (0, 0) to the node represent- ing 
the start node of the conserved (red) interval in the figure below. Imagine also a free taxi ride 
from the end node of the conserved interval to the sink. If such rides were available, then you 
could reach the starting node of the conserved interval for free, instead of incurring heavy penalties 
as in global alignment. Then, you could travel along the conserved interval to its end node, accumulating 
positive match scores. Finally, you could take another free ride from the end node of the conserved 
interval to the sink. The resulting score of this ride is equal to the alignment score of only the 
conserved intervals, as desired.
Connecting the source (0, 0) to every other node by adding a zero-weight edge and connecting every 
node to the sink (n, m) by a zero-weight edge will result in a DAG perfectly suited for solving the 
Local Alignment Problem, shown below. Because of the free taxi rides, we no longer need to construct 
a longest path between every pair of nodes in the graph - the longest path from source to sink yields 
an optimal local alignment!
The total number of edges in the above graph is O(|v| * |w|), which is still small. Since the runtime 
of finding a longest path in a DAG is defined by the number of edges in the graph, the resulting local 
alignment algorithm will be fast. As for computing the values si, j, adding zero-weight edges from (0, 0) 
to every node has made the source node (0, 0) a predecessor of every node (i, j). Therefore, there are 
now four edges entering (i, j), which adds only one new term to the longest path recurrence relation:



Also, because node (n, m) now has every other node as a predecessor, sn, m will be equal tothe largest 
value of si, j over the entire alignment graph.
You might still be wondering how we can take these free taxi rides through the align- ment graph. 
The point is that you are in charge of designing whatever Manhattan-like DAG you like, as long as 
it adequately models the specific alignment problem at hand. Transformations like free taxi rides 
will become a common theme in this chapter; various alignment problems can be solved by constructing 
an appropriate DAG with as few edges as possible (to minimize runtime), assigning edge weights to 
model the requirements of the problem, and then finding a longest path in this DAG.

CODE CHALLENGE: Solve the Local Alignment Problem.
     Input: Two protein strings written in the single-letter amino acid alphabet.
     Output: The maximum score of a local alignment of the strings, followed by a local alignment of these
     strings achieving the maximum score. Use the PAM250 scoring matrix and indel penalty sigma = 5.

Download PAM250 scoring matrix

Sample Input:
     MEANLY
     PENALTY

Sample Output:
     15
     EANL-Y
     ENALTY
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LocalAlignment {
    private ReadScoringMatrix matrix;
    private int[][] backtrack;
    private int[][] s;
    private final int SIGMA;
    private String seq1;
    private String seq2;
    private int maxI;
    private int maxJ;
    private int maxScore;

    public LocalAlignment(String string11, String string22, int sigma,
            Scanner scMatrix) throws FileNotFoundException {
        matrix = new ReadScoringMatrix(scMatrix);
        SIGMA = sigma;
        LCS(string11, string22);
        seq1 = "";
        seq2 = "";
        OutputLCS(backtrack, string11, string22, maxI, maxJ);
    }

    private void LCS(String string11, String string22) {
        int[][] scoreMatrix = matrix.matrix();
        ArrayList<Character> order = matrix.header();
        backtrack = new int[string11.length() + 1][string22.length() + 1];
        s = new int[string11.length() + 1][string22.length() + 1];
        for (int j = 1; j <= string22.length(); j++) {
            backtrack[0][j] = 1;
        }
        maxScore = 0;
        maxI = 0;
        maxJ = 0;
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
                int tempMax2 = Math.max(0, tempMax);
                s[i][j] = Math.max(tempMax2, diag);
                if (s[i][j] > maxScore) {
                    maxScore = s[i][j];
                    maxI = i;
                    maxJ = j;
                }
                if (s[i][j] == prev1)
                    backtrack[i][j] = 0;
                else if (s[i][j] == prev2)
                    backtrack[i][j] = 1;
                else
                    backtrack[i][j] = 2;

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
            }

            else if (i <= 0 && j <= 0) {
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
        while (!stackSeq1.isEmpty())
            seq1 += stackSeq1.pop();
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
        Scanner scMatrix = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/PAM250_1.txt"));
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_76_9-2.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        int sigma = -5;
        sc.close();
        LocalAlignment s = new LocalAlignment(string1, string2, sigma, scMatrix);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string2());
        System.out.println(s.string1());
    }
}
