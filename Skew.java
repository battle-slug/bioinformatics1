/*Minimum Skew Problem: Find a position in a genome minimizing the skew.
 Input: A DNA string Genome.
 Output: All integer(s) i minimizing Skewi (Genome) among all values of i (from 0 to |Genome|).

 CODE CHALLENGE: Solve the Minimum Skew Problem.

 Sample Input:
 TAAAGACTGCCGAGAGGCCAACACGAGTGCTAGAACGAGGGGCGTAAACGCGGGTCCGAT

 Sample Output:
 11 24
 * 
 * EXERCISE BREAK: Give all values of Skew(Prefixi (GAGCCACCGCGATA)) for i ranging from 0 to 14.

 Sample Input:
 CATGGGCATCGGCCATACGCC

 Sample Output:
 0 -1 -1 -1 0 1 2 1 1 1 0 1 2 1 0 0 0 0 -1 0 -1 -2
 * 
 */
import java.util.ArrayList;

public class Skew {
    private int[] allSkews;

    public Skew(String string) {
        allSkews = new int[string.length()];
        allSkews[0] = 0;
        for (int i = 1; i < string.length() - 1; i++) {
            String prefix = string.substring(0, i);
            int C = 0;
            int G = 0;
            for (int k = 0; k < prefix.length(); k++) {
                char tempChar = prefix.charAt(k);
                if (tempChar == 'C')
                    C++;
                if (tempChar == 'G')
                    G++;
            }
            allSkews[i] = G - C;
        }
    }

    public ArrayList<Integer> skew() {
        int len = allSkews.length;
        ArrayList<Integer> result = new ArrayList<Integer>();
        int min = allSkews[0];
        for (int i = 0; i < len; i++) {
            if (allSkews[i] < min) {
                min = allSkews[i];
            }
        }
        for (int i = 0; i < len - 1; i++) {
            if (allSkews[i] == min) {
                result.add(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/Salmonella_enterica.fasta");
        String fullLine = "";
        while (in.hasNextLine()) {
            String line = in.readLine();

            if (line.isEmpty() || line.charAt(0) == '>') {
            } else
                fullLine += line;
        }
        in.close();

        System.out.print("reading is complete " + '\n' + fullLine + '\n');
        Skew base = new Skew(fullLine);
        ArrayList<Integer> a = base.skew();
        // int count = 0;
        for (int f : a) {
            System.out.print(f + " ");
            if (f >= 500)
                System.out.println(fullLine.substring(f - 500, f + 500));
            else if (f < 500)
                System.out.println(fullLine.substring(0, 1000 - f));
            else if (f > fullLine.length() - 500)
                System.out.println(fullLine.substring(fullLine.length() - 1000,
                        fullLine.length() - 1));

            // count++;
        }
    }
}
