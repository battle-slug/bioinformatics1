import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// NOT SOLVED, DOESN'T WORK

public class SuffixTreeConstruction {

    private Edge[] tree = new Edge[5];
    private ArrayList<String> alphabet;
    private ArrayList<String> edges;
    private String text;

    public SuffixTreeConstruction(String text1) {
        text = text1;
        alphabet = new ArrayList<String>();
        edges = new ArrayList<String>();
        alphabet.add("A");
        alphabet.add("C");
        alphabet.add("G");
        alphabet.add("T");
        alphabet.add("$");

        for (int i = 0; i < text.length(); i++) {
            addString(i, text.substring(i));
        }

        outputEdges();
        Collections.sort(edges);
    }

    private void outputEdges() {

        for (Edge a : tree) {
            dfs(a);
        }

    }

    private void dfs(Edge a) {
        if (a == null)
            return;
        edges.add(text.substring(a.startingPosition, a.startingPosition
                + a.length));
        if (a.next == null)
            return;
        for (Edge b : a.next) {
            dfs(b);
        }

    }

    public void addString(int startingPosition, String string) {
        char tempChar = string.charAt(0);
        int index = alphabet.indexOf("" + tempChar);
        System.out.println("******************************");
        System.out.println("pattern starts at: " + startingPosition + " "
                + string);
        if (tree[index] == null) {
            Edge newEdge = new Edge(null, startingPosition, string.length());
            // newEdge.endingPosition = string.length()-1;
            newEdge.length = string.length();
            tree[index] = newEdge;
            System.out.println("to add: " + newEdge.startingPosition + " "
                    + text.substring(newEdge.startingPosition));

        } else if (tree[index] != null) {
            Edge tmpEdge = tree[index];
            if (tmpEdge.next == null) {
                for (int i = 1; i < string.length(); i++) {
                    if (string.charAt(i) != text
                            .charAt(tmpEdge.startingPosition + i)) {
                        System.out.println("to delete: "
                                + tmpEdge.startingPosition + " "
                                + text.substring(tmpEdge.startingPosition));
                        tmpEdge.next = new Edge[5];
                        Edge newEdgeNewSuffix = new Edge(tmpEdge,
                                startingPosition + i, string.length() - i);
                        System.out.println("to add: "
                                + newEdgeNewSuffix.startingPosition
                                + " "
                                + text.substring(
                                        newEdgeNewSuffix.startingPosition,
                                        newEdgeNewSuffix.startingPosition
                                                + newEdgeNewSuffix.length));
                        int newIndex = alphabet.indexOf("" + string.charAt(i));
                        tmpEdge.next[newIndex] = newEdgeNewSuffix;
                        Edge newEdgeOldSuffix = new Edge(tmpEdge,
                                tmpEdge.startingPosition + i, tmpEdge.length
                                        - i);
                        System.out.println("to add: "
                                + newEdgeOldSuffix.startingPosition
                                + " "
                                + text.substring(
                                        newEdgeOldSuffix.startingPosition,
                                        newEdgeOldSuffix.startingPosition
                                                + newEdgeOldSuffix.length));
                        int newIndex1 = alphabet.indexOf(""
                                + text.charAt(tmpEdge.startingPosition + i));
                        tmpEdge.next[newIndex1] = newEdgeOldSuffix;
                        tmpEdge.length = i;
                        System.out.println("upper edge is: "
                                + tmpEdge.startingPosition
                                + " "
                                + text.substring(tmpEdge.startingPosition,
                                        tmpEdge.startingPosition
                                                + tmpEdge.length));
                        // tmpEdge.endingPosition = tmpEdge.endingPosition-i;
                        break;
                    }
                }
            } else if (tmpEdge.next != null) {
                int i = 1;
                outer: while (tmpEdge != null) {
                    int j = 1;
                    while (j < tmpEdge.length) {
                        if (string.charAt(i + j) != text
                                .charAt(tmpEdge.startingPosition + j)) {
                            System.out.println("to delete: "
                                    + tmpEdge.startingPosition
                                    + " "
                                    + text.substring(tmpEdge.startingPosition,
                                            tmpEdge.startingPosition
                                                    + tmpEdge.length));

                            Edge[] tempNext = new Edge[5];
                            Edge newEdgeNewSuffix = new Edge(tmpEdge,
                                    startingPosition + i, string.length() - i);
                            System.out.println("to add: "
                                    + newEdgeNewSuffix.startingPosition
                                    + " "
                                    + text.substring(
                                            newEdgeNewSuffix.startingPosition,
                                            newEdgeNewSuffix.startingPosition
                                                    + newEdgeNewSuffix.length));
                            int newIndex = alphabet.indexOf(""
                                    + string.charAt(i + j));
                            tempNext[newIndex] = newEdgeNewSuffix;
                            Edge newEdgeOldSuffix = new Edge(tmpEdge,
                                    tmpEdge.startingPosition + j,
                                    tmpEdge.length - j);
                            newEdgeOldSuffix.next = tmpEdge.next;
                            System.out.println("to add: "
                                    + newEdgeOldSuffix.startingPosition
                                    + " "
                                    + text.substring(
                                            newEdgeOldSuffix.startingPosition,
                                            newEdgeOldSuffix.startingPosition
                                                    + newEdgeOldSuffix.length));
                            int newIndex1 = alphabet
                                    .indexOf(""
                                            + text.charAt(tmpEdge.startingPosition
                                                    + j));
                            tempNext[newIndex1] = newEdgeOldSuffix;
                            tmpEdge.next = tempNext;
                            tmpEdge.length = j;
                            System.out.println("upper edge is: "
                                    + tmpEdge.startingPosition
                                    + " "
                                    + text.substring(tmpEdge.startingPosition,
                                            tmpEdge.startingPosition
                                                    + tmpEdge.length));
                            // tmpEdge.endingPosition =
                            // tmpEdge.endingPosition-i;
                            break outer;
                        }
                        j++;
                    }
                    char lastChar = string.charAt(i);
                    int lastIndex = alphabet.indexOf("" + lastChar);
                    if (tmpEdge.next[lastIndex] == null) {
                        Edge newEdge = new Edge(tmpEdge, startingPosition + i,
                                string.length() - i);
                        tmpEdge.next[lastIndex] = newEdge;
                        System.out.println("to add: "
                                + newEdge.startingPosition
                                + " "
                                + text.substring(newEdge.startingPosition,
                                        newEdge.startingPosition
                                                + newEdge.length));
                        break outer;
                    } else
                        tmpEdge = tmpEdge.next[lastIndex];
                    i++;
                }
            }
        }

    }

    private class Edge {
        private Edge previous;
        private Edge[] next;
        private int startingPosition;
        private int length;

        private Edge(Edge start, int startingPosition, int length) {
            previous = start;
            this.startingPosition = startingPosition;
            this.length = length;
        }
    }

    public Iterable<String> out() {
        return edges;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(
                new File("/Users/alex/Downloads/dataset_1.txt"));
        String text = sc.nextLine();
        sc.close();
        SuffixTreeConstruction s = new SuffixTreeConstruction(text);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : s.out()) {
            System.out.println(a);
        }

    }
}
