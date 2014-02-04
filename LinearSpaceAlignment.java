import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// NOT SOLVED
public class LinearSpaceAlignment {
    private String seq1;
    private String seq2;
    private int maxI;
    private int maxJ;
    private int maxScore;
    private final int SIGMA = -5;
    private ReadScoringMatrix matrix;
    private String v;
    private String w;

    public LinearSpaceAlignment(String string11, String string22)
            throws FileNotFoundException {
        Scanner scMatrix = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/BLOSUM62.txt"));
        matrix = new ReadScoringMatrix(scMatrix);
        w = string22;
        v = string11;

        LSA(0, v.length(), 0, w.length());
    }

    private void LSA(int top, int bottom, int left, int right)
            throws FileNotFoundException {
        int middle = (left + right) / 2;
        MiddleEdgeInLinearSpace middleEdge = new MiddleEdgeInLinearSpace(v, w);
        int i = middleEdge.x1;
        int direction = middleEdge.direction;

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
                "/Users/alex/Downloads/dataset_76_9-2.txt"));
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        LinearSpaceAlignment s = new LinearSpaceAlignment(string1, string2);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.score());
        System.out.println(s.string2());
        System.out.println(s.string1());
    }
}
