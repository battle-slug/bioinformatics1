/*Given Text and Trie(Patterns), we can quickly check whether any string from Patterns matches a prefix of Text. 
To do so, we start reading symbols from the beginning of Text and see what string these symbols "spell" 
as we proceed along the path downward from the root of the trie, as illustrated in the figure below. 
For each new symbol in Text, if we encounter this symbol along an edge leading down from the present 
node, then we continue along this edge; otherwise, we stop and conclude that no string in Patterns 
matches a prefix of Text. If we make it all the way to a leaf, then the pattern spelled out by this 
path matches a prefix of Text.
PREFIXTRIEMATCHING finds whether any strings in Patterns match a prefix of Text. To find whether any 
Patterns match a substring of Text starting at position k, we chop off the first k - 1 symbols from 
Text and run PREFIXTRIEMATCHING on the shortened string. As a result, to solve the Multiple Pattern 
Matching Problem, we simply iterate PREFIXTRIEMATCHING |Text| times, chopping the first symbol off 
of Text before each new iteration.
CODE CHALLENGE: Implement TRIEMATCHING to solve the Multiple Pattern Matching Problem.
Input: A string Text and a collection of strings Patterns.
Output: All starting positions in Text where a string from Patterns appears as a substring.

Sample Input:
AATCGGGTTCAATCGGGGT
ATCG
GGGT

Sample Output:
1 4 11 15

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class TrieMatching {

    private Nod tree = new Nod(0, 'V', null);
    private ArrayList<Integer> positions;
    private ArrayList<String> alphabet;

    public TrieMatching() {
        alphabet = new ArrayList<String>();
        positions = new ArrayList<Integer>();
        alphabet.add("A");
        alphabet.add("C");
        alphabet.add("G");
        alphabet.add("T");
    }

    public void addString(String string) { // builds R-trie from all patterns,
        for (int i = 0; i < string.length(); i++) {
            char tempChar = string.charAt(i);
            int index = alphabet.indexOf("" + tempChar); // converts a letter
                                                         // into the index
                                                         // basing on the
                                                         // alphabet list
            if (tree.next[index] != null) {
                tree = tree.next[index];
            } else {
                tree.next[index] = new Nod(0, tempChar, tree);// 0 in the field
                                                              // 'number' means
                                                              // that this node
                                                              // is not the end
                                                              // of the pattern
                tree = tree.next[index];
            }
        }
        tree.number = 1; // 1 in the field 'number' means the end of the pattern
        returnToRoot();
    }

    public void findAll(String text) { // this method runs each prefix of the
                                       // text through the trie of patterns
        for (int i = 0; i < text.length(); i++) {
            String subString = text.substring(i);
            for (int j = 0; j < subString.length(); j++) {
                char currentChar = subString.charAt(j);
                int index = alphabet.indexOf("" + currentChar);
                if (tree.next[index] != null) {
                    tree = tree.next[index];
                    if (tree.number == 1) {
                        positions.add(i);
                        break;
                    }
                } else
                    break; // if no end found neither no way through the trie
                           // with next simbol, then done with this prefix

            }
            returnToRoot();
        }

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

    private void returnToRoot() {
        while (tree.previous != null) {
            tree = tree.previous;
        }
    }

    public Iterable<Integer> out() {
        return positions;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_93_6.txt"));
        String text = sc.nextLine();
        TrieMatching s = new TrieMatching();
        while (sc.hasNextLine()) {
            String pattern = sc.nextLine();
            s.addString(pattern);
        }
        s.findAll(text);
        sc.close();
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (int a : s.out()) {
            System.out.print(a + " ");
        }

    }
}
