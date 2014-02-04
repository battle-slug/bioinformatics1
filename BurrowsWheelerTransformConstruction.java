/* To this end, let's consider a different method of converting the repeats of a string into runs that 
was proposed by Burrows and Wheeler in 1994. First, form all possible cyclic rotations of Text; 
a cyclic rotation is defined by chopping off a suffix from the end of Text and appending this suffix 
to the beginning of Text. Next - similarly to suffix arrays - order all the cyclic rotations of Text 
lexicographically to form a |Text| * |Text| matrix of symbols that we call the Burrows-Wheeler matrix 
and denote by M(Text). The figure below illustrates the construction of M(Text).
Notice that the first column of M(Text) contains the symbols of Text ordered lexico- graphically, 
which is just the naive compression of Text that we already described. In turn, the second column of
M(Text) contains the second symbols of all cyclic rotations of Text, and so it too represents a (different) 
rearrangement of symbols from Text. The same reasoning applies to show that any column of M(Text) is 
some rearrangement of the symbols of Text. We are interested in the last column of M(Text), called the 
Burrows-Wheeler transform of Text, or BWT(Text), which is highlighted in the figure below.
Burrows-Wheeler Transform Construction Problem: Construct the Burrows-Wheeler transform of a string.
Input: A string Text.
Output: BWT(Text).

CODE CHALLENGE: Solve the Burrows-Wheeler Transform Construction Problem.

Sample Input:
GCGTGCCTGGTCA$

Sample Output:
ACTGGCT$TGCGGC
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BurrowsWheelerTransformConstruction {
    private ArrayList<String> cyclicRotations;
    private String M;

    public BurrowsWheelerTransformConstruction(String text) {
        cyclicRotations = new ArrayList<String>();
        for (int i = 0; i < text.length(); i++) {
            String rotation = text.substring(i) + text.substring(0, i);
            cyclicRotations.add(rotation);
        }
        Collections.sort(cyclicRotations);
        M = "";
        for (String a : cyclicRotations) {
            M = M + a.charAt(a.length() - 1);
        }
    }

    private String out() {
        return M;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_97_4.txt"));
        String text = sc.nextLine();
        sc.close();
        BurrowsWheelerTransformConstruction s = new BurrowsWheelerTransformConstruction(
                text);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.out());

    }

}
