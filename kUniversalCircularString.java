/*
 * 
 * Furthermore, now that you know how to use the de Bruijn graph to solve the String Reconstruction Problem, 
 * you can construct a k-universal string for any value of k.

We should note that de Bruijn was interested in constructing k-universal circular strings. 
For example, 00011101 is a 3-universal circular string, as it contains each of the eight binary 3-mers 
(000, 001, 011, 111, 110, 101,010, and 100) exactly once

Just like its analogue for linear strings, the k-Universal Circular Binary String Problem is just 
a specific case of a more general problem, which requires us to reconstruct a circular string given 
its k-mer composition. This problem models the assembly of a circular genome containing a single chromosome, 
like the genomes of most bacteria. As shown in the figure below, we can reconstruct a circular string 
from its k-mer composition by finding an Eulerian cycle in the de Bruijn graph constructed from 
a collection of all binary k-mers.

Even though finding a 20-universal string amounts to finding an Eulerian cycle in a graph with over 
a million edges, we now have a fast algorithm for solving this problem. Let Patterns be the set 
of all 2k binary k-mers. The only thing we need to do is solve the k-Universal Circular String Problem 
is to find an Eulerian cycle in DeBruijn(Patterns). We refer to the graph DeBruijn(Patterns) as 
UniversalGraphk and note that its nodes represent all possible binary (k - 1)-mers. A directed 
edge connects (k - 1)-mer Pattern1 to (k - 1)-mer Pattern2 in UniversalGraphk if there exists a 
k-mer whose prefix is Pattern1 and whose suffix is Pattern2.

CODE CHALLENGE: Solve the k-Universal Circular String Problem.
     Input: An integer k.
     Output: A k-universal circular string.

Sample Input:
     4

Sample Output:
     0000110010111101
 *************************************
     WORKS FOR UP TO K = 17 (time = 21 sec for k = 17)
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class kUniversalCircularString {
    private String string;

    public kUniversalCircularString(int k) {
        AllKmersBinary kmers = new AllKmersBinary(k);
        DeBruijnGraphFromKmers graph = new DeBruijnGraphFromKmers(
                kmers.resultIt());
        ArrayList<String> allVertices = graph.allData();
        EulerianCycle cycle = new EulerianCycle(allVertices);
        String[] output = cycle.cycle();
        string = output[0];
        for (int i = 1; i < output.length - k + 1; i++) {
            String a = output[i];
            string += a.substring(a.length() - 1);
        }

    }

    public String output() {
        return string;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(
                new File("/Users/alex/Downloads/dataset_1.txt"));
        int k = sc.nextInt();
        sc.close();
        System.out.println(k);
        kUniversalCircularString s = new kUniversalCircularString(k);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.output());
    }
}
