/*
 * Even after read breaking, most assemblies still have gaps in k-mer coverage, causing 
 * the de Bruijn graph to have missing edges, and so the search for an Eulerian path fails. 
 * In this case, biologists often settle on assembling contigs (long, contiguous segments 
 * of the genome) rather than entire chromosomes. For example, a typical bacterial 
 * sequencing project results in about 100 contigs, ranging in length from a few thousand 
 * to a few hundred thousand nucleotides. For most genomes, the order of these contigs 
 * along the genome remains unknown. Needless to say, biologists would prefer to have 
 * the entire genomic sequence, but the cost of ordering the contigs into a final 
 * assembly and closing the gaps using other more expensive experimental methods is often prohibitive.
 * 
 * Fortunately, we can derive contigs from a de Bruijn graph. A path in a graph is called 
 * non-branching if in(v) = out(v) = 1 for each intermediate node v of this path, i.e., 
 * for each node except the starting and ending node of a path. A maximal non-branching 
 * path is a non-branching path that cannot be extended into a longer non-branching path. 
 * We are interested in these paths because the strings of nucleotides that they spell out, 
 * which we call contigs, must be present in any assembly with a given k-mer composition. 
 * For example, the de Bruijn graph below, constructed for the 3-mer composition of TAATGCCATGGGATGTT , 
 * has 9 maximal non-branching paths that spell out the contigs TAAT, TGTT, TGCCAT, ATG, ATG, ATG, TGG, GGG, and GGAT. 
 * In practice, biologists have no choice but to break genomes into contigs, even in the case of perfect coverage 
 * (like in the figure below), since repeats prevent us from being able to infer a unique Eulerian path.
 * 
 * 
 * Contig Generation Problem: Generate the contigs from a collection of reads (with imperfect coverage).
     Input: A collection of k-mers Patterns.
     Output: All contigs in DeBruijn(Patterns).

CODE CHALLENGE: Solve the Contig Generation Problem.

Sample Input:
     ATG
     ATG
     TGT
     TGG
     CAT
     GGA
     GAT
     AGA

Sample Output:
     AGA ATG ATG CAT GAT TGGA TGT
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Random;
import java.util.Scanner;

public class ContigGeneration {
    private ArrayList<String> contigs;
    HashMap<String, Integer> entries;
    HashMap<String, Integer> exits;
    ArrayList<String> allVerticDisjoint;
    private Hashtable<String, ArrayList<edge>> graph;

    String start;
    String end;

    public ContigGeneration(ArrayList<String> Dna) {
        contigs = new ArrayList<String>();
        formGraph(Dna);
        for (String a : allVerticDisjoint) {
            if (!entries.containsKey(a) || !exits.containsKey(a)) {
                String string = findContig(a);
                contigs.add(string);
            } else if (1 != entries.get(a) || 1 < exits.get(a)) {
                String string = findContig(a);
                contigs.add(string);

            }
        }
        Collections.sort(contigs);
    }

    private String findContig(String vertex) {
        Stack<String> newStack = new Stack<String>();
        ArrayList<String> reversePath = new ArrayList<String>();
        newStack.push(vertex);

        while (!newStack.isEmpty()) {
            String topVertex = newStack.pop();
            reversePath.add(topVertex);
            ArrayList<edge> topEdges = graph.get(topVertex);
            int count = 0;
            if (topEdges != null) {
                for (int j = 0; j < topEdges.size(); j++) {
                    edge a = topEdges.get(j);
                    if (!a.marked()
                            && entries.get(a.end()) == exits.get(a.end())
                            && entries.get(a.end()) == 1) {
                        count++;
                        a.mark();
                        topEdges.set(j, a);
                        graph.put(topVertex, topEdges);
                        newStack.push(a.end());
                        break;
                    }
                }
            }
            if (count == 0) {
                ArrayList<edge> tempEdges = graph.get(topVertex);
                if (tempEdges != null) {
                    for (int j = 0; j < tempEdges.size(); j++) {
                        edge a = tempEdges.get(j);
                        if (!a.marked()) {
                            a.mark();
                            tempEdges.set(j, a);
                            graph.put(topVertex, tempEdges);
                            reversePath.add(a.end());
                            break;

                        }
                    }
                }
            }
        }
        String string = vertex;
        for (int l = 1; l < reversePath.size(); l++) {
            String tempVertex = reversePath.get(l);
            string += tempVertex.substring(tempVertex.length() - 1);
        }
        return string;
    }

    public void addEdge(String a, String b) {

        edge tempEdge = new edge(a, b);
        if (!graph.containsKey(a)) {
            ArrayList<edge> tempList = new ArrayList<edge>();
            tempList.add(tempEdge);
            graph.put(a, tempList);
        } else {
            ArrayList<edge> tempList = graph.get(a);
            if (!tempList.contains(tempEdge)) {
                tempList.add(tempEdge);
                graph.put(a, tempList);
            }
        }
    }

    private class edge {
        private String a;
        private String b;
        private boolean marked;

        public edge(String start, String end) {
            a = start;
            b = end;
            marked = false;
        }

        public boolean marked() {
            return marked;
        }

        public String start() {
            return a;
        }

        public String end() {
            return b;
        }

        public void mark() {
            marked = true;
        }

        public boolean equals(edge edge1) {
            if (this.a == edge1.a && this.b == edge1.b)
                return true;
            return false;
        }
    }

    private void formGraph(ArrayList<String> Dna) {
        graph = new Hashtable<String, ArrayList<edge>>();
        allVerticDisjoint = new ArrayList<String>();
        entries = new HashMap<String, Integer>();
        exits = new HashMap<String, Integer>();
        for (int i = 0; i < Dna.size(); i++) {
            String a = Dna.get(i);
            String firstVertex = a.substring(0, a.length() - 1);
            String secondVertex = a.substring(1);
            allVerticDisjoint.add(firstVertex);
            addEdge(firstVertex, secondVertex);
            if (entries.containsKey(secondVertex)) {
                entries.put(secondVertex, entries.get(secondVertex) + 1);
            } else
                entries.put(secondVertex, 1);
            if (exits.containsKey(firstVertex)) {
                exits.put(firstVertex, exits.get(firstVertex) + 1);
            } else
                exits.put(firstVertex, 1);

        }
        start = "";
        end = "";
        for (String a : allVerticDisjoint) {
            if (exits.containsKey(a) && entries.containsKey(a)) {
                if (entries.get(a) < exits.get(a)) {
                    start = a;
                } else if (entries.get(a) > exits.get(a)) {
                    end = a;
                }
            } else if (!exits.containsKey(a)) {
                end = a;
            } else if (!entries.containsKey(a)) {
                start = a;
            }
        }
    }

    public ArrayList<String> contigs() {
        return contigs;
    }

    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_59_5.txt"));
        ArrayList<String> DnaFull = new ArrayList<String>();
        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            DnaFull.add(dna);
        }
        sc.close();
        System.out.println("For size = " + DnaFull.size() + " of k = "
                + DnaFull.get(0).length());
        long begin = System.currentTimeMillis();
        ContigGeneration s = new ContigGeneration(DnaFull);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : s.contigs()) {
            System.out.print(a + " ");
        }

    }

}
