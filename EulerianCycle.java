/*
 * Euler's Theorem is particularly useful because it means that we can determine whether a directed 
 * graph is Eulerian simply by checking whether the graph is balanced and strongly connected. 
 * Furthermore, the proof of Euler's Theorem offers an example of what mathematicians call 
 * a constructive proof, which not only proves the desired result, but also provides us with 
 * a method for constructing the object we need. In short, we track Leo's movements until he 
 * inevitably produces an Eulerian cycle in a balanced and strongly connected graph Graph.
 * 
This is an algorithm to find an Eulerian circuit in a connected graph in which every vertex
has even degree.
1. Choose any vertex v and push it onto a stack. Initially all edges are unmarked.
2. While the stack is nonempty, look at the top vertex, u, on the stack. If u has an
unmarked incident edge, say, to a vertex w, then push w onto the stack and mark the
edge uw. On the other hand, if u has no unmarked incident edge, then pop u off the
stack and print it.
When the stack is empty, you will have printed a sequence of vertices that correspond to an
Eulerian circuit in back order.

CODE CHALLENGE: Solve the Eulerian Cycle Problem.
     Input: The adjacency list of an Eulerian directed graph.
     Output: An Eulerian cycle in this graph.

Sample Input:
     0 -> 3
     1 -> 0
     2 -> 1,6
     3 -> 2
     4 -> 2
     5 -> 4
     6 -> 5,8
     7 -> 9
     8 -> 7
     9 -> 6

Sample Output:
     6->8->7->9->6->5->4->2->1->0->3->2->6

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Random;
import java.util.Scanner;

public class EulerianCycle {
    private Hashtable<String, ArrayList<edge>> graph;
    private ArrayList<String> initialVertices;
    private Stack<String> reversePath;

    public EulerianCycle() {
        graph = new Hashtable<String, ArrayList<edge>>();
        initialVertices = new ArrayList<String>();
        reversePath = new Stack<String>();
    }

    public EulerianCycle(ArrayList<String> Dna) {
        graph = new Hashtable<String, ArrayList<edge>>();
        initialVertices = new ArrayList<String>();
        reversePath = new Stack<String>();
        for (String a : Dna) {
            String[] vertices = a.split(" -> ");
            String firstVertex = vertices[0];
            String[] vertices2 = vertices[1].split(",");
            for (String b : vertices2) {
                addEdge(firstVertex, b);
            }
        }
        findEuler();

    }

    public void findEuler() {
        Random rnd = new Random();
        Stack<String> newStack = new Stack<String>();
        int tempIndex = rnd.nextInt(initialVertices.size());
        String tempVertex = initialVertices.get(tempIndex);
        initialVertices.remove(tempIndex);
        newStack.push(tempVertex);
        while (!newStack.isEmpty()) {
            String topVertex = newStack.peek();
            ArrayList<edge> topEdges = graph.get(topVertex);
            int count = 0;
            for (int j = 0; j < topEdges.size(); j++) {
                edge a = topEdges.get(j);
                if (!a.marked()) {
                    count++;
                    a.mark();
                    topEdges.set(j, a);
                    graph.put(topVertex, topEdges);
                    newStack.push(a.end());
                    break;
                }
            }
            if (count == 0) {
                reversePath.push(newStack.pop());
            }

        }
    }

    public String[] cycle() {
        String[] res = new String[reversePath.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = reversePath.pop();
        }
        return res;
    }

    public void addEdge(String a, String b) {
        initialVertices.add(a);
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

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> Dna = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_57_2-3.txt"));

        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();
        EulerianCycle s = new EulerianCycle();
        for (String a : Dna) {
            String[] vertices = a.split(" -> ");
            String firstVertex = vertices[0];
            String[] vertices2 = vertices[1].split(",");
            for (String b : vertices2) {
                s.addEdge(firstVertex, b);
            }
        }
        s.findEuler();
        AllKmersBinary kmers = new AllKmersBinary(4);
        DeBruijnGraphFromKmers graph = new DeBruijnGraphFromKmers(
                kmers.resultIt());
        ArrayList<String> allVertices = graph.allData();
        EulerianCycle cycle = new EulerianCycle(allVertices);

        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = cycle.cycle();
        for (String a : output) {
            System.out.print(a + "->");
        }
    }
}
