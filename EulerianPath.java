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

We can now check if a directed graph has an Eulerian cycle, but what about an Eulerian path?
 Consider the de Bruijn graph on the left in the Figure 64, which we already know has an Eulerian 
 path, but which does not have an Eulerian cycle because nodes TA and TT are not balanced. 
 However, note that we can transform this Eulerian path into an Eulerian cycle by adding a single 
 edge connecting TT and TA, as shown in Figure 64.
 
 More generally, consider a graph that does not have an Eulerian cycle but does have an Eulerian path.
  If an Eulerian path in this graph connects a node v to a different node w, then the graph is nearly 
  balanced, meaning that all its nodes except v and w are balanced. In this case, adding an extra edge 
  from w to v transforms the Eulerian path into an Eulerian cycle. Thus, a nearly balanced graph has 
  an Eulerian path if and only if adding an edge between its unbalanced nodes makes the graph balanced 
  and strongly connected.
  
  THis code uses another approaches: in the main string it looks for the vertex that has
  more entries than exits, and one that has more exits than entries.
  As said before, we can add add edge between them, but this code just starts eulerian circle algorithm 
  not from the random point, but from the one that has more exits than entries.
  After having the whole job done we have a path instead of circle as start and end aren't connected.

CODE CHALLENGE: Solve the Eulerian Path Problem.
     Input: The adjacency list of a directed graph that has an Eulerian path.
     Output: An Eulerian path in this graph.

Sample Input:
     0 -> 2
     1 -> 3
     2 -> 1
     3 -> 0,4
     6 -> 3,7
     7 -> 8
     8 -> 9
     9 -> 6

Sample Output:
     6->7->8->9->6->3->0->2->1->3->4

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Random;
import java.util.Scanner;

public class EulerianPath {
    private Hashtable<String, ArrayList<edge>> graph;
    private ArrayList<String> initialVertices;
    private Stack<String> reversePath;

    public EulerianPath() {
        graph = new Hashtable<String, ArrayList<edge>>();
        initialVertices = new ArrayList<String>();
        reversePath = new Stack<String>();
    }

    public EulerianPath(ArrayList<String> Dna) {
        graph = new Hashtable<String, ArrayList<edge>>();
        initialVertices = new ArrayList<String>();
        reversePath = new Stack<String>();

        HashMap<String, Integer> entries = new HashMap<String, Integer>();
        HashMap<String, Integer> exits = new HashMap<String, Integer>();
        ArrayList<String> allVertices = new ArrayList<String>();
        for (String a : Dna) {
            String[] vertices = a.split(" -> ");
            String firstVertex = vertices[0];
            if (!allVertices.contains(firstVertex))
                allVertices.add(firstVertex);
            String[] vertices2 = vertices[1].split(",");
            exits.put(firstVertex, vertices2.length);
            for (String b : vertices2) {
                addEdge(firstVertex, b);
                if (entries.containsKey(b)) {
                    entries.put(b, entries.get(b) + 1);
                } else
                    entries.put(b, 1);
                if (!allVertices.contains(b))
                    allVertices.add(b);
            }
        }
        String start = "";
        String end = "";
        for (String a : allVertices) {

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

        System.out.println("Start and end are + " + start + "->" + end);
        findEuler(start);
    }

    public EulerianPath(Scanner sc) {
        graph = new Hashtable<String, ArrayList<edge>>();
        initialVertices = new ArrayList<String>();
        reversePath = new Stack<String>();
        ArrayList<String> Dna = new ArrayList<String>();

        while (sc.hasNextLine()) {
            String dna = sc.nextLine();
            Dna.add(dna);
        }
        sc.close();

        HashMap<String, Integer> entries = new HashMap<String, Integer>();
        HashMap<String, Integer> exits = new HashMap<String, Integer>();
        ArrayList<String> allVertices = new ArrayList<String>();
        for (String a : Dna) {
            String[] vertices = a.split(" -> ");
            String firstVertex = vertices[0];
            if (!allVertices.contains(firstVertex))
                allVertices.add(firstVertex);
            String[] vertices2 = vertices[1].split(",");
            exits.put(firstVertex, vertices2.length);
            for (String b : vertices2) {
                addEdge(firstVertex, b);
                if (entries.containsKey(b)) {
                    entries.put(b, entries.get(b) + 1);
                } else
                    entries.put(b, 1);
                if (!allVertices.contains(b))
                    allVertices.add(b);
            }
        }
        String start = "";
        String end = "";
        for (String a : allVertices) {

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

        System.out.println(start + "->" + end);
        findEuler(start);
    }

    private void findEuler(String start) {
        Stack<String> newStack = new Stack<String>();
        String tempVertex = start;
        Random rnd = new Random();
        initialVertices.remove(tempVertex);
        newStack.push(tempVertex);
        while (!newStack.isEmpty()) {
            String topVertex = newStack.peek();
            ArrayList<edge> topEdges = graph.get(topVertex);
            int count = 0;
            if (topEdges != null) {
                int rndIndex = rnd.nextInt(topEdges.size());
                edge a = topEdges.get(rndIndex);
                if (!a.marked()) {
                    count++;
                    a.mark();
                    topEdges.set(rndIndex, a);
                    graph.put(topVertex, topEdges);
                    newStack.push(a.end());
                } else if (a.marked()) {
                    for (int j = 0; j < topEdges.size(); j++) {
                        edge a1 = topEdges.get(j);
                        if (!a1.marked()) {
                            count++;
                            a1.mark();
                            topEdges.set(j, a1);
                            graph.put(topVertex, topEdges);
                            newStack.push(a1.end());
                            break;
                        }
                    }
                }
            }
            if (count == 0) {
                reversePath.push(newStack.pop());
            }

        }
    }

    public String[] path() {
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

        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_57_5-3.txt"));
        EulerianPath s = new EulerianPath(sc);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        String[] output = s.path();

        for (String a : output) {
            System.out.print(a + "->");
        }
    }
}
