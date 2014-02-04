/*you may have guessed that the best way to determine the amino acid composition of 
 * a peptide from its experimental spectrum would be to take the smallest masses 
 * present in the spectrum (between 57 and 200 Da). However, if only a single amino 
 * acid mass is missing, then this approach will not be able to reconstruct the 
 * peptide's amino acid composition.

Let's take a different approach. Say that our experimental spectrum contains the masses 
of subpeptides NQE and NQ. If we subtract these two masses, then we will obtain the mass 
E for free, even if it was not present in the experimental spectrum! If the underlying 
peptide is NQEL, then we can also find the mass of E by subtracting the masses 
of QE and Q or NQEL and LNQ.

Following this example, we define the convolution of a spectrum by taking all positive 
differences of masses in the spectrum. The tables on the next steps show the convolutions 
of the theoretical and simulated spectra of NQEL that we encountered before (spectra reproduced below).
 * 
 * Spectral Convolution Problem: Compute the convolution of a spectrum.
     Input: A collection of integers Spectrum.
     Output: The list of elements in the convolution of Spectrum. If an element has multiplicity k, it should
     appearexactly k times; you may return the elements in any order.
     CODE CHALLENGE: Solve the Spectral Convolution Problem.

Sample Input:
     0 137 186 323

Sample Output:
     137 137 186 186 323 49
 */

import java.util.ArrayList;
import java.util.Arrays;

public class SpectralConvolution {
    private ArrayList<Integer> out;

    public SpectralConvolution(ArrayList<Integer> table) {
        out = new ArrayList<Integer>();
        Integer[] table1 = table.toArray(new Integer[table.size()]);

        Arrays.sort(table1);
        for (int i = 1; i < table1.length; i++) {
            for (int k = i - 1; k >= 0; k--) {
                int tempC = table1[i] - table1[k];
                if (tempC > 0)
                    out.add(tempC);
            }
        }
    }

    public int[] outAll() {
        int[] outArr = new int[out.size()];
        for (int i = 0; i < out.size(); i++) {
            outArr[i] = out.get(i);
        }
        Arrays.sort(outArr);
        return outArr;
    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<Integer> table = new ArrayList<Integer>();

        In sc = new In("/Users/alex/Downloads/dataset_26_4.txt");
        Integer pep;
        while (!sc.isEmpty()) {
            pep = sc.readInt();
            table.add(pep);
        }
        sc.close();
        SpectralConvolution s = new SpectralConvolution(table);
        int[] out = s.outAll();
        for (int a : out) {
            System.out.print(a + " ");
        }
        System.out.println("");

        // System.out.println(s.outAll());
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
    }
}
