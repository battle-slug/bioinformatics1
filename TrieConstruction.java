/* The reason why the runtime of BRUTEFORCEPATTERNMATCHING is so high is that each string in 
 * Patterns has to traverse Text separately. If you think about Text as a long road, then our 
 * goal is to herd the strings Patterns onto a bus so that we only need to make one trip from 
 * one end of Text to the other. In more formal terms, we would like to organize Patterns into 
 * a data structure to prevent multiple passes down Text and to reduce the runtime from 
 * O(|Text|*|Patterns|) to O(|Text|). To this end, we will consolidate Patterns into a 
 * special type of directed tree called a trie (pronounced "try" to differentiate it from "tree"), 
 * which is written Trie(Patterns) and has the following properties (see the figure below).

The trie has a single node with indegree 0, called the root.
Each edge of Trie(Patterns) is labeled with a letter of the alphabet.
Edges leading out of a given node have distinct labels and do not connect to other paths.
Every string in Patterns is spelled out by concatenating the letters along some path from the root downward.
Every path from the root to a leaf, or node with outdegree 0, spells a string from Patterns.

The most obvious way to construct Trie(Patterns) is by iteratively adding each string from Patterns 
to the growing trie. We will assume for the sake of simplicity that no string in Patterns is 
a prefix of another string in Patterns.

Trie Construction Problem: Construct a trie on a set of patterns.
     Input: A collection of strings Patterns.
     Output: Trie(Patterns).

STOP and Think: How can we use the trie to help us with multiple pattern matching?
        
        CODE CHALLENGE: Solve the Trie Construction Problem.
        Input: A collection of strings Patterns.
        Output: The adjacency list corresponding to Trie(Patterns), in the following format. If Trie(Patterns) has
        n nodes, first label the root with 1 and then label the remaining nodes with the integers 2 through n in
        any order you like. Each edge of the adjacency list of Trie(Patterns) will be encoded by a triple: the first
        two members of the triple must be the integers labeling the initial and terminal nodes of the edge,
        respectively; the third member of the triple must be the symbol labeling the edge.

   Sample Input:
        GGTA
        CG
        GGC

   Sample Output:
        1 2 G
        2 3 G
        3 4 T
        4 5 A
        3 6 C
        1 7 C
        7 8 G

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class TrieConstruction {
    private Nod tree = new Nod(1, 'V', null);
    private ArrayList<String> alphabet;
    private ArrayList<String> edges;
    private int newEdgeNumber = 2;

    public TrieConstruction() {
        alphabet = new ArrayList<String>();
        edges = new ArrayList<String>();
        alphabet.add("A");
        alphabet.add("C");
        alphabet.add("G");
        alphabet.add("T");
    }

    public void addString(String string) {
        for (int i = 0; i < string.length(); i++) {
            char tempChar = string.charAt(i);
            int index = alphabet.indexOf("" + tempChar);
            if (tree.next[index] != null) {
                tree = tree.next[index];
            } else {
                tree.next[index] = new Nod(newEdgeNumber, tempChar, tree);
                edges.add(tree.number + " " + newEdgeNumber + " " + tempChar);
                tree = tree.next[index];
                newEdgeNumber++;
            }
        }
        returnToRoot();
    }

    private void returnToRoot() {
        while (tree.previous != null) {
            tree = tree.previous;
        }
    }

    public Iterable<String> out() {
        return edges;
    }

    private class Nod {
        private char thisChar;
        private Nod[] next = new Nod[4]; // because we have alphabet of four
                                         // ACGT, it will be R-trie with R = 4
        private int number;
        private Nod previous;

        private Nod(int newNumber, char newChar, Nod previous) {
            number = newNumber;
            thisChar = newChar;
            this.previous = previous;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(
                new File("/Users/alex/Downloads/dataset_1.txt"));
        TrieConstruction s = new TrieConstruction();
        while (sc.hasNextLine()) {
            String string = sc.nextLine();
            s.addString(string);
        }
        sc.close();
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : s.out()) {
            System.out.println(a);
        }

    }
}
