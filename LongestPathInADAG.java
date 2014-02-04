/*
 * 
 * The backtracking method can be generalized to construct a longest path in any DAG. Whenever we compute sa as

Figure

we simply need to store which predecessor of a was used in the computation of sa so that we can backtrack later on. 
You are now ready to use backtracking to find the longest path in an arbitrary DAG.
 * 
 * CODE CHALLENGE: Solve the Longest Path in a DAG Problem.
     Input: An integer representing the source node of a graph, followed by an integer representing the sink
     node of the graph, followed by a list of edges in the graph. The edge notation 0->1:7 indicates that
     an edge connects node 0 to node 1 with weight 7.
     Output: The length of a longest path from source to sink in the graph, followed by a longest path.

Sample Input:
     0
     4
     0->1:7
     0->2:4
     2->3:2
     1->4:1
     3->4:3

Sample Output:
     9
     0->2->3->4
     
     THis program does following:
     1. Read from Scanner and form a graph
     2. Go from each vertex, if the sink is not reachable from this vertex - add this vertex to the list to further deleting from initialVertices and
     deleting all edges that contain this vertex from the graph
     3. Go from source, and add to the list to further deleting those vertices that aren't reachable from the source
     4. Delete all found on the steps 2 and 3
     5. Do the topological sort using dfs and stack
     6. Start from the source and go all paths to the sink, each time updating distances basing on previously updated and update relevant edges info
     7. Backtrace the path from the sink, it will be the longest one, as it was being updating all the time on the step 6
     8. Distances[sink] contains longest distance
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Scanner;

public class LongestPathInADAG {
    private int s;
    private int t;
    private Hashtable<Integer, ArrayList<MyEdge>> graph;
    private ArrayList<Integer> initialVertices;
    private Stack<Integer> topologicalOrder;
    private Hashtable<Integer, ArrayList<Integer>> adj;
    private boolean[] marked;
    private boolean[] markedWhileTopologicalSort;
    private int[] distances;
    private int[] edges;
    private Stack<Integer> longestPath;
    private int maxVert;
    private ArrayList<Integer> reachableVertices;

    public LongestPathInADAG(Scanner sc) {
        s = sc.nextInt();
        t = sc.nextInt();
        graph = new Hashtable<Integer, ArrayList<MyEdge>>();
        initialVertices = new ArrayList<Integer>();
        adj = new Hashtable<Integer, ArrayList<Integer>>();
        maxVert = 0;
        String AA = sc.nextLine();
        while (sc.hasNextLine()) {
            String string = sc.nextLine();
            String[] temp1 = string.split("->");
            String[] temp2 = temp1[1].split(":");
            addEdge(Integer.parseInt(temp1[0]), Integer.parseInt(temp2[0]),
                    Integer.parseInt(temp2[1]));
        }
        removeIrrelevantEdges();
        topologicalSort();
        findLongest(s, t);
    }

    private void findLongest(int s, int t) {
        distances = new int[maxVert + 1];
        edges = new int[maxVert + 1];
        while (!topologicalOrder.isEmpty()) {
            int currentVertex = topologicalOrder.pop();
            if (graph.containsKey(currentVertex)) {
                ArrayList<MyEdge> currentEdges = graph.get(currentVertex);
                for (MyEdge a : currentEdges) {
                    if (distances[currentVertex] + a.weight() > distances[a
                            .end()]) {
                        distances[a.end()] = distances[currentVertex]
                                + a.weight();
                        edges[a.end()] = a.start();

                    }
                }
            }
        }
    }

    public int distance() {
        return distances[t];
    }

    public int[] path() {
        longestPath = new Stack<Integer>();
        getPath();
        int[] toReturn = new int[longestPath.size()];
        for (int i = 0; i < toReturn.length; i++) {
            toReturn[i] = longestPath.pop();
        }
        return toReturn;
    }

    private void getPath() {
        int temp = t;
        while (true) {
            longestPath.push(temp);
            if (temp == s)
                break;
            temp = edges[temp];
        }
    }

    private void removeIrrelevantEdges() {
        markedWhileTopologicalSort = new boolean[maxVert + 1];
        ArrayList<Integer> toRemove = new ArrayList<Integer>();
        reachableVertices = new ArrayList<Integer>();
        for (int a : initialVertices) {
            dfs4topologicalSort(a);
            if (!reachableVertices.contains(t)) {
                toRemove.add(a);
            }
            reachableVertices.clear();
            Arrays.fill(markedWhileTopologicalSort, Boolean.FALSE);
        }
        dfs4topologicalSort(s);
        for (int a : initialVertices) {
            if (!reachableVertices.contains(a))
                toRemove.add(a);
        }
        reachableVertices.clear();

        initialVertices.removeAll(toRemove);
        for (int a : toRemove) {
            graph.remove(a);
        }
        for (int a : initialVertices) {
            if (graph.containsKey(a)) {
                ArrayList<MyEdge> temp = graph.get(a);
                ArrayList<MyEdge> toRemove2 = new ArrayList<MyEdge>();
                for (MyEdge b : temp) {
                    if (toRemove.contains(b.end()))
                        toRemove2.add(b);
                }
                temp.removeAll(toRemove2);
                graph.put(a, temp);
            }
        }

    }

    private void dfs4topologicalSort(int a) {
        markedWhileTopologicalSort[a] = true;
        if (adj.containsKey(a)) {
            for (int w : adj.get(a)) {
                if (!markedWhileTopologicalSort[w])
                    dfs4topologicalSort(w);
            }
        }
        reachableVertices.add(a);
    }

    public void addEdge(int a, int b, int weight) {
        if (!initialVertices.contains(a))
            initialVertices.add(a);
        if (a > maxVert)
            maxVert = a;
        if (b > maxVert)
            maxVert = b;

        MyEdge tempEdge = new MyEdge(a, b, weight);
        if (!graph.containsKey(a)) {
            ArrayList<MyEdge> tempList = new ArrayList<MyEdge>();
            tempList.add(tempEdge);
            graph.put(a, tempList);
        } else {
            ArrayList<MyEdge> tempList = graph.get(a);
            if (!tempList.contains(tempEdge)) {
                tempList.add(tempEdge);
                graph.put(a, tempList);
            }
        }
        if (!adj.containsKey(a)) {
            ArrayList<Integer> tempList = new ArrayList<Integer>();
            tempList.add(b);
            adj.put(a, tempList);
        } else {
            ArrayList<Integer> tempList = adj.get(a);
            if (!tempList.contains(b)) {
                tempList.add(b);
                adj.put(a, tempList);
            }
        }
    }

    private void topologicalSort() {
        marked = new boolean[maxVert + 1];
        topologicalOrder = new Stack<Integer>();
        for (int a : initialVertices) {
            if (!marked[a])
                dfs(a);
        }
    }

    private void dfs(int a) {
        marked[a] = true;
        if (adj.containsKey(a)) {
            for (int w : adj.get(a)) {
                if (!marked[w])
                    dfs(w);
            }
        }
        topologicalOrder.push(a);
    }

    private class MyEdge {
        private int a;
        private int b;
        private int weight;

        public MyEdge(int start, int end, int weight) {
            a = start;
            b = end;
            this.weight = weight;
        }

        public int start() {
            return a;
        }

        public int end() {
            return b;
        }

        public int weight() {
            return weight;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();

        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_74_7-6.txt"));
        LongestPathInADAG s = new LongestPathInADAG(sc);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.distance());
        int[] output = s.path();

        for (int i = 0; i < output.length - 1; i++) {
            System.out.print(output[i] + "->");
        }
        System.out.print(output[output.length - 1]);
    }
}
