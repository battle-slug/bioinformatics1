/*
 * CODE CHALLENGE: Solve the String Composition Problem.
     Input: An integer k and a string Text.
     Output: Compositionk(Text), where the k-mers are written in lexicographic order.

Sample Input:
     5
     CAATCCAAC

Sample Output:
     AATCC
     ATCCA
     CAATC
     CCAAC
     TCCAA
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class StringComposition {
    String[] kmers;

    public StringComposition(int k, String dna) {
        kmers = new String[dna.length() - k + 1];
        allKmers(dna, k);
        Arrays.sort(kmers);

    }

    private void allKmers(String string, int k) {
        for (int i = 0; i < string.length() - k + 1; i++) {
            kmers[i] = string.substring(i, i + k);
        }
    }

    public String[] result() {
        return kmers;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(
                new File("/Users/alex/Downloads/dataset_1.txt"));
        int k = sc.nextInt();
        String AA = sc.nextLine();
        AA = sc.nextLine();
        sc.close();
        StringComposition s = new StringComposition(k, AA);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.result();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
