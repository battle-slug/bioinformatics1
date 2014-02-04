/*
CODE CHALLENGE: Solve the Overlap Graph Problem (restated below).
     Input: A collection Patterns of k-mers.
     Output: The overlap graph Overlap(Patterns), in the form of an adjacency list.
     
     Checking whether suffix of String 1 (.substring(1, .length) matches prefix of String 2(.substring(0, .length-1)
     So after full matching we'll potentially get string.length = input.size(), because every matching gives us exactly 1 nucleotide.

Sample Input:
     ATGCG
     GCATG
     CATGC
     AGGCA
     GGCAT

Sample Output:
     AGGCA -> GGCAT
     CATGC -> ATGCG
     GCATG -> CATGC
     GGCAT -> GCATG
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Scanner;

public class OverlapGraphProblem {
    private String[] overlaps;
    private ArrayList<String> pairs;
    Hashtable<String, ArrayList<String>> edges;

    public OverlapGraphProblem(ArrayList<String> Dna, String string) { // all
                                                                       // edges
                                                                       // adjacent
                                                                       // to the
                                                                       // given
                                                                       // one
                                                                       // will
                                                                       // be in
                                                                       // the
                                                                       // same
                                                                       // string
                                                                       // devided
                                                                       // with
                                                                       // ","
        edges = new Hashtable<String, ArrayList<String>>();
        pairs = new ArrayList<String>();
        for (int i = 0; i < Dna.size(); i++) {
            String kmerFirst = Dna.get(i);
            for (int j = 0; j < Dna.size(); j++) {
                String kmerSecond = Dna.get(j);
                if (kmerFirst.substring(1).equals(
                        kmerSecond.substring(0, kmerFirst.length() - 1))) {
                    pairs.add(kmerFirst + " -> " + kmerSecond);
                    if (!edges.containsKey(kmerFirst)) {
                        ArrayList<String> temp = new ArrayList<String>();
                        temp.add(kmerSecond);
                        edges.put(kmerFirst, temp);
                    } else {
                        ArrayList<String> temp = edges.get(kmerFirst);
                        if (!temp.contains(kmerSecond)) {
                            temp.add(kmerSecond);
                            edges.put(kmerFirst, temp);
                        }
                    }
                }
            }
        }
        overlaps = pairs.toArray(new String[pairs.size()]);
        Arrays.sort(overlaps);
    }

    public OverlapGraphProblem(ArrayList<String> Dna, int number) { // FOR PAIRS
                                                                    // all edges
                                                                    // adjacent
                                                                    // to the
                                                                    // given one
                                                                    // will be
                                                                    // in the
                                                                    // same
                                                                    // string
                                                                    // devided
                                                                    // with ","
        edges = new Hashtable<String, ArrayList<String>>();
        pairs = new ArrayList<String>();
        for (int i = 0; i < Dna.size(); i++) {
            String kmerFirst = Dna.get(i);
            String[] pair1 = kmerFirst.split("\\|");
            for (int j = 0; j < Dna.size(); j++) {
                String kmerSecond = Dna.get(j);
                String[] pair2 = kmerSecond.split("\\|");
                if (pair1[0].substring(1).equals(
                        pair2[0].substring(0, pair2[0].length() - 1))
                        && pair1[1].substring(1).equals(
                                pair2[1].substring(0, pair2[1].length() - 1))) {
                    pairs.add(kmerFirst + " -> " + kmerSecond);
                    if (!edges.containsKey(kmerFirst)) {
                        ArrayList<String> temp = new ArrayList<String>();
                        temp.add(kmerSecond);
                        edges.put(kmerFirst, temp);
                    } else {
                        ArrayList<String> temp = edges.get(kmerFirst);
                        if (!temp.contains(kmerSecond)) {
                            temp.add(kmerSecond);
                            edges.put(kmerFirst, temp);
                        }
                    }
                }
            }
        }
        overlaps = pairs.toArray(new String[pairs.size()]);
        Arrays.sort(overlaps);
    }

    public OverlapGraphProblem(ArrayList<String> Dna) {
        pairs = new ArrayList<String>();
        for (int i = 0; i < Dna.size(); i++) {
            String kmerFirst = Dna.get(i);
            for (int j = 0; j < Dna.size(); j++) {
                String kmerSecond = Dna.get(j);
                if (kmerFirst.substring(1).equals(
                        kmerSecond.substring(0, kmerFirst.length() - 1))) {
                    pairs.add(kmerFirst + " -> " + kmerSecond);
                }
            }
        }
        overlaps = pairs.toArray(new String[pairs.size()]);
        Arrays.sort(overlaps);
    }

    public ArrayList<String> overlapsWOrepeats() {
        ArrayList<String> toReturn = new ArrayList<String>();
        Enumeration<String> e = edges.keys();
        while (e.hasMoreElements()) {
            String element = e.nextElement();
            ArrayList<String> temp = edges.get(element);
            element += " -> ";
            if (temp.size() > 1) {
                for (int i = 0; i < temp.size() - 1; i++) {
                    element += temp.get(i) + ",";
                }
            }
            element += temp.get(temp.size() - 1);
            toReturn.add(element);
        }
        return toReturn;
    }

    public ArrayList<String> overlapsAL() {
        return pairs;
    }

    public String[] overlaps() {
        return overlaps;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_52_7.txt"));

        // String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        OverlapGraphProblem s = new OverlapGraphProblem(Dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.overlaps();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
