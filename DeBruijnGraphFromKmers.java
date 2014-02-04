/*
 * DeBruijn Graph from k-mers Problem: Construct the de Bruijn graph from a set of k-mers.
     Input: A collection of k-mers Patterns.
     Output: The adjacency list of the de Bruijn graph DeBruijn(Patterns).

CODE CHALLENGE: Solve the de Bruijn Graph from k-mers Problem.

Sample Input:
     GAGG
     GGGG
     GGGA
     CAGG
     AGGG
     GGAG

Sample Output:
     AGG -> GGG
     CAG -> AGG
     GAG -> AGG
     GGA -> GAG
     GGG -> GGA,GGG
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Scanner;

public class DeBruijnGraphFromKmers {
    private String[] allVertices;
    private Hashtable<String, ArrayList<String>> graph;
    private ArrayList<String> allData;

    public DeBruijnGraphFromKmers(ArrayList<String> Dna) {
        graph = new Hashtable<String, ArrayList<String>>();
        for (int i = 0; i < Dna.size(); i++) {
            String edge = Dna.get(i);
            String firstVertex = edge.substring(0, edge.length() - 1);
            String secondVertex = edge.substring(1);
            if (graph.containsKey(firstVertex)) {
                ArrayList<String> adjVertices = graph.get(firstVertex);
                if (!adjVertices.contains(secondVertex))
                    adjVertices.add(secondVertex);
                Collections.sort(adjVertices);
                graph.put(firstVertex, adjVertices);

            } else {
                ArrayList<String> adjVertices = new ArrayList<String>();
                adjVertices.add(secondVertex);
                graph.put(firstVertex, adjVertices);
            }
        }
        extractAllToString();

    }

    private void extractAllToString() {
        Enumeration<String> e = graph.keys();
        allData = new ArrayList<String>();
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
        // allVertices = allData.toArray(new String[allData.size()]);

    }

    public String[] allVertices() {
        return allData.toArray(new String[allData.size()]);
    }

    public ArrayList<String> allData() {
        return allData;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_54_7.txt"));

        // String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        DeBruijnGraphFromKmers s = new DeBruijnGraphFromKmers(Dna);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.allVertices();
        for (String a : output) {
            System.out.println(a);
        }
    }
}
