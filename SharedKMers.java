/*We say that a k-mer is shared by two genomes if either the k-mer or its reverse complement appears in each genome. 
 * Below are four pairs of 3-mers (shown in bold) that are shared by AAACTCATC and TTTCAAATC; note that the second pair 
 * of 3-mers are reverse complements of each other.

Figure

A shared k-mer can be represented by an ordered pair (x, y), where x is the starting position of the k-mer in the first 
genome and y is the starting position of the k-mer in the second genome. For the genomes above, these shared k-mers are 
(0,4), (0,0), (4,2), and (6,6).
 * Shared k-mers Problem: Given two strings, find all their shared k-mers.
     Input: An integer k and two strings.
     Output: All k-mers shared by these strings, in the form of ordered pairs (x, y).

CODE CHALLENGE: Solve the Shared k-mers Problem.

Sample Input:
     3
     AAACTCATC
     TTTCAAATC

Sample Output:
     (0, 4)
     (0, 0)
     (4, 2)
     (6, 6)
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Scanner;
import java.util.Hashtable;

public class SharedKMers {
    private int k;
    private Hashtable<String, ArrayList<Integer>> positions1;
    private Hashtable<String, ArrayList<Integer>> positions2;
    private Hashtable<String, String> strings;

    public SharedKMers(int kk, String string1, String string2) {
        long begin = System.currentTimeMillis();
        positions1 = new Hashtable<String, ArrayList<Integer>>();
        positions2 = new Hashtable<String, ArrayList<Integer>>();
        strings = new Hashtable<String, String>();
        k = kk;
        for (int i = 0; i < string1.length() - k + 1; i++) {
            String kmer = string1.substring(i, i + k);
            if (!positions1.containsKey(kmer)) {
                ArrayList<Integer> tempList = new ArrayList<Integer>();
                tempList.add(i);
                positions1.put(kmer, tempList);
            } else {
                ArrayList<Integer> tempList = positions1.get(kmer);
                tempList.add(i);
                positions1.put(kmer, tempList);
            }
        }

        for (int i = 0; i < string2.length() - k + 1; i++) {
            String kmer = string2.substring(i, i + k);
            if (!positions2.containsKey(kmer)) {
                ArrayList<Integer> tempList = new ArrayList<Integer>();
                tempList.add(i);
                positions2.put(kmer, tempList);
            } else {
                ArrayList<Integer> tempList = positions2.get(kmer);
                tempList.add(i);
                positions2.put(kmer, tempList);
            }
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Generating took " + (end1 - begin) + "ms");

        Enumeration<String> e = positions2.keys();
        while (e.hasMoreElements()) {
            String kmer = e.nextElement();

            if (positions1.containsKey(kmer)) {
                ArrayList<Integer> tempList1 = positions1.get(kmer);
                ArrayList<Integer> tempList2 = positions2.get(kmer);
                String tempString = "";
                for (int a : tempList1) {
                    for (int b : tempList2) {
                        tempString = "(" + a + ", " + b + ")";
                        strings.put(tempString, tempString);
                    }
                }

            } else {

                StringBuilder kmerRevBuilder = new StringBuilder();
                int len = kmer.length();
                if (kmer.charAt(len - 1) == 'A')
                    kmerRevBuilder.append('T');
                if (kmer.charAt(len - 1) == 'T')
                    kmerRevBuilder.append('A');
                if (kmer.charAt(len - 1) == 'C')
                    kmerRevBuilder.append('G');
                if (kmer.charAt(len - 1) == 'G')
                    kmerRevBuilder.append('C');

                for (int i1 = len - 2; i1 >= 0; i1--) {
                    if (kmer.charAt(i1) == 'A')
                        kmerRevBuilder.append('T');
                    if (kmer.charAt(i1) == 'T')
                        kmerRevBuilder.append('A');
                    if (kmer.charAt(i1) == 'C')
                        kmerRevBuilder.append('G');
                    if (kmer.charAt(i1) == 'G')
                        kmerRevBuilder.append('C');
                }
                String kmerRev = kmerRevBuilder.toString();
                if (positions1.containsKey(kmerRev)) {
                    ArrayList<Integer> tempList1 = positions1.get(kmerRev);
                    ArrayList<Integer> tempList2 = positions2.get(kmer);
                    String tempString = "";
                    for (int a : tempList1) {
                        for (int b : tempList2) {
                            tempString = "(" + a + ", " + b + ")";
                            strings.put(tempString, tempString);
                        }
                    }

                }
            }
        }

    }

    public Iterable<String> out() {
        return strings.values();
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_90_2-5.txt"));
        int k = sc.nextInt();
        String AA = sc.nextLine();
        String string1 = sc.nextLine();
        String string2 = sc.nextLine();
        sc.close();
        SharedKMers s = new SharedKMers(k, string1, string2);

        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");

        for (String a : s.out()) {
            System.out.println(a);
        }

    }
}
