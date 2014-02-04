/*CODE CHALLENGE: Solve the De Bruijn Graph from a String Problem.
     Input: An integer k and a string Text.
     Output: DeBruijnk(Text).
all same vertices are glued together, so graph shrinks. All edges are the same, 
so sometimes two or more different edges beetwen two vertices

Sample Input:
     4
     AAGATTCTCTAC

Sample Output:
     AAG -> AGA
     AGA -> GAT
     ATT -> TTC
     CTA -> TAC
     CTC -> TCT
     GAT -> ATT
     TCT -> CTA,CTC
     TTC -> TCT
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Scanner;

public class DeBruijnGraphfromAString {
    private String[] allVertices;
    private Hashtable<String, ArrayList<String>> graph;

    public DeBruijnGraphfromAString(int k, String dna) {
        int k2 = k - 1;
        graph = new Hashtable<String, ArrayList<String>>();
        for (int i = 0; i <= dna.length() - k2; i++) {
            String firstVertix = dna.substring(i, i + k2);
            ArrayList<String> adjVertices = new ArrayList<String>();
            for (int j = 0; j <= dna.length() - k2; j++) {
                String secondVertix = dna.substring(j, j + k2);
                if (firstVertix.substring(1).equals(
                        secondVertix.substring(0, secondVertix.length() - 1))
                        && !adjVertices.contains(secondVertix)) {

                    adjVertices.add(secondVertix);
                }
            }
            if (graph.contains(firstVertix)) {
                adjVertices.addAll(graph.get(firstVertix));
                Collections.sort(adjVertices);
                graph.put(firstVertix, adjVertices);
            } else {
                Collections.sort(adjVertices);
                graph.put(firstVertix, adjVertices);
            }
        }
        extractAllToString();

    }

    private void extractAllToString() {
        Enumeration<String> e = graph.keys();
        ArrayList<String> allData = new ArrayList<String>();
        while (e.hasMoreElements()) {
            String vertex = e.nextElement();
            ArrayList<String> adj = graph.get(vertex);
            if (!adj.isEmpty()) {
                vertex += " -> ";
                for (int i = 0; i < adj.size() - 1; i++) {
                    vertex += adj.get(i) + ",";
                }
                vertex += adj.get(adj.size() - 1);
                allData.add(vertex);
            }
        }
        Collections.sort(allData);
        allVertices = allData.toArray(new String[allData.size()]);

    }

    public String[] allVertices() {
        return allVertices;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_53_6.txt"));
        int k = sc.nextInt();
        String dna = sc.nextLine();
        dna = sc.nextLine();
        sc.close();
        DeBruijnGraphfromAString s = new DeBruijnGraphfromAString(k, dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.allVertices();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
