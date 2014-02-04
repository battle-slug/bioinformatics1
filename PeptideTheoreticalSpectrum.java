/*
     Generating Theoretical Spectrum Problem: Generate the theoretical spectrum of a cyclic peptide.
     Input: An amino acid string Peptide.
     Output: Cyclospectrum(Peptide).

CODE CHALLENGE: Solve the Generating Theoretical Spectrum Problem.

Sample Input:
     LEQN

Sample Output:
     0 113 114 128 129 227 242 242 257 355 356 370 371 484
 */

import java.util.ArrayList;
import java.util.Arrays;

public class PeptideTheoreticalSpectrum {
    private int[] massesArr;

    public PeptideTheoreticalSpectrum(String line) {
        ArrayList<String> subPeps = subPeptides(line);
        fillMasses(subPeps);
    }

    public PeptideTheoreticalSpectrum(ArrayList<Integer> line) {
        ArrayList<ArrayList<Integer>> subPeps = subPeptides(line);
        fillMassesInt(subPeps);
    }

    public ArrayList<String> subPeptides(String line) {
        // generates all subpeptides, if two occurrences, counts each.
        ArrayList<String> base = new ArrayList<String>();
        int len = line.length();
        for (int i = 0; i < len; i++) {
            String subline = line.substring(i);
            for (int l = 1; l < subline.length() + 1; l++) {
                String subLine2 = subline.substring(0, l);
                base.add(subLine2);
            }
        }
        for (int i = 1; i < len - 1; i++) {
            for (int l = i + 1; l < len; l++) {
                String subLine = line.substring(l, len) + line.substring(0, i);
                base.add(subLine);
            }
        }
        // System.out.println(base);
        return base;
    }

    public ArrayList<ArrayList<Integer>> subPeptides(ArrayList<Integer> line) {
        // generates all subpeptides, if two occurrences, counts each.
        ArrayList<ArrayList<Integer>> base = new ArrayList<ArrayList<Integer>>();
        int len = line.size();
        for (int i = 0; i < len; i++) {
            ArrayList<Integer> subline = new ArrayList<Integer>();
            for (int k = i; k < line.size(); k++) {
                subline.add(line.get(k));
            }
            for (int l = 1; l < subline.size() + 1; l++) {
                ArrayList<Integer> subLine2 = new ArrayList<Integer>();
                for (int k = 0; k < l; k++) {
                    subLine2.add(subline.get(k));
                }
                base.add(subLine2);
            }
        }
        for (int i = 1; i < len; i++) {
            for (int l = i + 1; l < len; l++) {
                ArrayList<Integer> subLine = new ArrayList<Integer>();
                for (int k = l; k < len; k++) {
                    subLine.add(line.get(k));
                }
                for (int m = 0; m < i; m++) {
                    subLine.add(line.get(m));
                }
                // subLine.addAll(line.subList(0, i-1));
                base.add(subLine);
            }
        }
        // System.out.println(base);
        return base;
    }

    private void fillMassesInt(ArrayList<ArrayList<Integer>> subPeps) {
        massesArr = new int[subPeps.size() + 1];
        massesArr[0] = 0;
        for (int i = 0; i < subPeps.size(); i++) {
            ArrayList<Integer> subPep = subPeps.get(i);
            int tempMass = 0;
            for (int m : subPep) {
                tempMass += m;
            }
            massesArr[i + 1] = tempMass;
        }
        Arrays.sort(massesArr);
    }

    private void fillMasses(ArrayList<String> subPeps) {
        IntegralMassTable table = new IntegralMassTable();
        massesArr = new int[subPeps.size() + 1];
        massesArr[0] = 0;
        for (int i = 0; i < subPeps.size(); i++) {
            String subPep = subPeps.get(i);
            massesArr[i + 1] = table.massPeptide(subPep);
        }
        Arrays.sort(massesArr);
    }

    public int[] masses() {
        return massesArr;
    }

    public static <E> void main(String[] args) {
        // In in = new In("/Users/alex/Downloads/dataset_20_3-3.txt");
        // String line = in.readLine();
        // in.close();{57, 71, 87, 97}
        long begin = System.currentTimeMillis();
        // PeptideTheoreticalSpectrum asd = new
        // PeptideTheoreticalSpectrum(line);
        ArrayList<Integer> line1 = new ArrayList<Integer>();
        line1.add(57);
        line1.add(71);
        line1.add(87);
        line1.add(97);
        PeptideTheoreticalSpectrum asd = new PeptideTheoreticalSpectrum(line1);

        int[] res = asd.masses();
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
        System.out.println("");
        PeptideTheoreticalSpectrum asd1 = new PeptideTheoreticalSpectrum("GASP");

        int[] res1 = asd1.masses();
        for (int i = 0; i < res1.length; i++) {
            System.out.print(res1[i] + " ");
        }
        System.out.println("");

        long end1 = System.currentTimeMillis();
        System.out.println((end1 - begin) + "ms");
    }
}
