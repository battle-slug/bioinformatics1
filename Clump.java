// We defined a k-mer as a "clump" if it appears many times within a short interval 
// of the genome. More formally, given integers L and t, a k-mer Pattern forms an 
// (L, t)-clump inside a (larger) string Genome if there is an interval of Genome 
// of length L in which this k-mer appears at least t times.

// Clump Finding Problem: Find patterns forming clumps in a string.
//     Input: A string Genome, and integers k, L, and t.
//     Output: All distinct k-mers forming (L, t)-clumps in Genome.

/*
 * Clump Finding Problem: Find patterns forming clumps in a string.
 Input: A string Genome, and integers k, L, and t.
 Output: All distinct k-mers forming (L, t)-clumps in Genome.

 Sample Input:
 CGGACTCGACAGATGTGAAGAACGACAATGTGAAGACTCGACACGACAGAGTGAAGAGAAGAGGAAACATTGTAA
 5 50 4

 Sample Output:
 CGACA GAAGA
 */

import java.util.ArrayList;

public class Clump {
    private ArrayList<String> result;

    public Clump(String string, int k, int L, int t) {
        int len = string.length() - L;
        result = new ArrayList<String>();
        for (int i = 0; i < len; i++) {
            Database a = new Database(string.substring(i, i + L), k, t);
            ArrayList<Entry> arr = a.getAll();
            for (Entry entry : arr) {

                if (entry.amount() >= t && !result.contains(entry.string()))
                    result.add(entry.string());
            }
        }
    }

    public ArrayList<String> result() {

        return result;
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/stepic_dataset.txt");
        String line = in.readLine();
        int k = in.readInt();
        int L = in.readInt();
        int t = in.readInt();
        in.close();
        Clump base = new Clump(line, k, L, t);
        ArrayList<String> a = base.result();
        // int count = 0;
        for (String f : a) {
            System.out.print(f + " ");
            // count++;
        }
        System.out.print(a.size());

    }

}
