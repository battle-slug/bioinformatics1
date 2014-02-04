import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/*
 CODE CHALLENGE: Find the length of a longest path in the Manhattan Tourist Problem.
 Input: Integers n and m, followed by an n x (m + 1) matrix down and an (n + 1) x m matrix right.
 The two matrices are separated by the - symbol.
 Output: The length of a longest path from source (0, 0) to sink (n, m) in the n x m rectangular grid whose
 edges are defined by the matrices down and right.

 Sample Input:
 4
 4
 1 0 2 4 3
 4 6 5 2 1
 4 4 5 2 1
 5 6 8 5 3
 -
 3 2 4 0
 3 2 4 2
 0 7 3 3
 3 3 0 2
 1 3 2 2

 Sample Output:
 34
 */

public class ManhattanTourist {
    private int n;
    private int m;
    private int[][] paths;

    public ManhattanTourist(int n1, int m1, int[][] right, int[][] down) {
        n = n1;
        m = m1;
        paths = new int[n + 1][m + 1];
        paths[0][0] = 0;
        for (int i = 1; i <= n; i++) {
            paths[i][0] = paths[i - 1][0] + right[i - 1][0];
        }
        for (int j = 1; j <= m; j++) {
            paths[0][j] = paths[0][j - 1] + down[0][j - 1];
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                paths[i][j] = Math.max(paths[i - 1][j] + right[i - 1][j],
                        paths[i][j - 1] + down[i][j - 1]);
            }
        }
    }

    public int longest() {
        return paths[n][m];
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<String> rawdown = new ArrayList<String>();
        ArrayList<String> rawright = new ArrayList<String>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_72_9.txt"));
        int n = sc.nextInt();
        int m = sc.nextInt();
        String AA = sc.nextLine();
        for (int i = 0; i < n; i++) {
            String d = sc.nextLine();
            rawdown.add(d);
        }
        AA = sc.nextLine();
        for (int i = 0; i < n + 1; i++) {
            String r = sc.nextLine();
            rawright.add(r);
        }
        sc.close();
        int[][] down = new int[n][m + 1];
        int[][] right = new int[n + 1][m];
        for (int i = 0; i < n; i++) {
            String[] temp = rawdown.get(i).split(" ");
            for (int j = 0; j < temp.length; j++) {
                down[i][j] = Integer.parseInt(temp[j]);
            }
        }
        for (int i = 0; i < n + 1; i++) {
            String[] temp = rawright.get(i).split(" ");
            for (int j = 0; j < temp.length; j++) {
                right[i][j] = Integer.parseInt(temp[j]);
            }
        }

        ManhattanTourist s = new ManhattanTourist(n, m, down, right);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.longest());
    }
}
