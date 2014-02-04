/*
 * EXERCISE BREAK: Give the (3,2)-mer composition of TAATGCCATGGGATGTT in lexicographic order. 
 * Include repeats, and return your answer as a list on a single line.
 * 
 */

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;

public class PairedCompositionKD {
    public static void main(String[] args) throws FileNotFoundException {
        int k = 3;
        int d = 2;
        ArrayList<String> all = new ArrayList<String>();
        String dna = "TAATGCCATGGGATGTT";
        for (int i = 0; i < dna.length() - k - k - d + 1; i++) {
            all.add("(" + dna.substring(i, i + k) + "|"
                    + dna.substring(i + k + d, i + k + d + k) + ")");
        }
        Collections.sort(all);
        for (String a : all) {
            System.out.print(a + ", ");
        }
    }
}
