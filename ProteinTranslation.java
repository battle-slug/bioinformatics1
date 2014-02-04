/*
     
     Protein Translation Problem: Translate an RNA string into an amino acid string.
     Input: An RNA string Pattern.
     Output: The translation of Pattern into an amino acid string Peptide.

CODE CHALLENGE: Solve the Protein Translation Problem.

Notes:

The "Stop" codon should not be translated, as shown in the sample below.
For your convenience, we provide a downloadable RNA codon table indicating which codons encode which amino acids.
Download RNA Codon Table

Sample Input:
     AUGGCCAUGGCGCCCAGAACUGAGAUCAAUAGUACCCGUAUUAACGGGUGA

Sample Output:
     MAMAPRTEINSTRING
     
 */

import java.util.Hashtable;

public class ProteinTranslation {
    private String protein;

    public ProteinTranslation(String line) {
        protein = "";
        RNAcodonTable codons = new RNAcodonTable();
        Hashtable<String, String> table = codons.rnaToProtein();
        int len = line.length() - 3;
        for (int i = 0; i < len; i += 3) {
            String temp = line.substring(i, i + 3);
            protein += table.get(temp);
        }
    }

    public String protein() {
        return protein;
    }

    public static <E> void main(String[] args) {
        In in = new In("/Users/alex/Downloads/rosalind_prot.txt");
        String line = in.readLine();
        in.close();
        long begin = System.currentTimeMillis();
        ProteinTranslation asd = new ProteinTranslation(line);
        long end1 = System.currentTimeMillis();
        System.out.println((end1 - begin) + "ms");
        System.out.println(asd.protein());
    }
}
