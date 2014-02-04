/*Instead of checking all peptides with a given mass, our new approach to solving the Cyclopeptide
 *  Sequencing Problem works by slowly building candidate linear peptides whose theoretical 
 *  spectra are "consistent" with the experimental spectrum. Given an experimental spectrum Spectrum, 
 *  we will form a collection List of candidate linear peptides initially consisting of the 0-peptide, 
 *  which is just an empty string "" having mass 0. At the next step, we will expand List to contain 
 *  all linear peptides of length 1. We continue this process, creating 18 new peptides of length k + 1 
 *  for each amino acid string Peptide of length k in List by appending every possible amino acid mass to the end of Peptide.

 *  To prevent the number of candidate peptides from increasing exponentially, every time we expand List, 
 *  we trim it by keeping only those linear peptides that remain "consistent" with the experimental spectrum. 
 *  We then check to see if any of these new linear peptides, when circularized, provides a solution 
 *  to the Cyclopeptide Sequencing Problem.
 * 
 * 
 * branch-and-bound algorithms. Each such algorithm consists of a branching step to increase 
 * the number of candidate solutions, followed by a bounding step. In our branch-and-bound 
 * algorithm for the Cyclopeptide Sequencing Problem, the branching step will extend each candidate 
 * peptide of length k into 18 peptides of length k + 1, and the bounding step will remove inconsistent peptides from consideration.
 CODE CHALLENGE: Implement CYCLOPEPTIDESEQUENCING (pseudocode reproduced below).

Note: After the failure of the first brute-force algorithm we considered, you may be hesitant to implement 
this algorithm for fear that its runtime will be prohibitive. The potential problem with CYCLOPEPTIDESEQUENCING 
is that it may generate incorrect k-mers at intermediate stages (i.e., k-mers that are not subpeptides of 
a correct solution). You may wish to wait to implement CYCLOPEPTIDESEQUENCING until after the next section, 
where we will analyze this algorithm.

    CYCLOPEPTIDESEQUENCING(Spectrum)
        List <- {0-peptide}
        while List is nonempty
            List <- Expand(List)
            for each peptide Peptide in List
                if Cyclospectrum(Peptide) = Spectrum
                    output Peptide
                    remove Peptide from List
                else if Peptide is not consistent with Spectrum
                    remove Peptide from List

Sample Input:
     0 113 128 186 241 299 314 427

Sample Output:
     186-128-113 186-113-128 128-186-113 128-113-186 113-186-128 113-128-186
 */

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CycloPeptideSequencing {
    private IntegralMassTable tableOfMasses; // table of pairs AA - its mass
                                             // with some useful methods
    private ArrayList<Integer> initMasses; // stores all initial 1-mers
    private ArrayList<ArrayList<Integer>> allMasses; // stores all consistent
                                                     // masses
    private int maxMass; // Stores the mass of the whole peptide
    private ArrayList<String> resultingStrings; // Stores resulted strings to
                                                // output
    private ArrayList<Integer> table; // stores Spectrum that we need to
                                      // sequence

    public CycloPeptideSequencing(ArrayList<Integer> table1) {
        tableOfMasses = new IntegralMassTable();
        initMasses = new ArrayList<Integer>();
        allMasses = new ArrayList<ArrayList<Integer>>();
        maxMass = 0;
        long begin = System.currentTimeMillis();
        this.table = (ArrayList<Integer>) table1.clone();
        for (int pep : table) {
            if (tableOfMasses.contains(pep)) {

                if (!initMasses.contains(pep)) { // constructs 1-mers and stores
                                                 // them in the allMasses, [0]
                                                 // stores the sum
                    ArrayList<Integer> newPep = new ArrayList<Integer>();
                    newPep.add(pep);
                    newPep.add(pep);
                    allMasses.add(newPep);
                }
                initMasses.add(pep); // adds AA found in the experimental data
                                     // to the initMasses
            }
            if (pep > maxMass)
                maxMass = pep;
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Construction of initial tables took "
                + (end1 - begin) + "ms");

        fillMasses(0);
        long end2 = System.currentTimeMillis();
        System.out.println("Filling of masses took " + (end2 - end1) + "ms");
        allMasses.trimToSize();
        long end3 = System.currentTimeMillis();
        System.out.println("Trimming took " + (end3 - end2) + "ms");
        resultingStrings = makeStrings();
        long end4 = System.currentTimeMillis();
        System.out.println("Construction of strings " + (end4 - end3) + "ms");
    }

    private ArrayList<String> makeStrings() { // removes inconsistent peptides
                                              // by comparing their spectrum
                                              // with the given Spectrum
        tableOfMasses = new IntegralMassTable(); // and constructs strings to
                                                 // output
        Hashtable<String, String> hash = new Hashtable<String, String>();
        ArrayList<String> result = new ArrayList<String>();
        for (ArrayList<Integer> a : allMasses) {
            if (a != null) {
                String temp = "";
                for (int b = 1; b < a.size(); b++) {
                    temp += tableOfMasses.nameByMass(a.get(b)); // constructs
                                                                // string of
                                                                // letters for
                                                                // the class
                                                                // PeptideTheoreticalSpectrum
                }
                PeptideTheoreticalSpectrum Spectrum = new PeptideTheoreticalSpectrum(
                        temp);
                int gg = 0;
                while (Spectrum.masses()[gg] == table.get(gg)) { // checks
                                                                 // whether two
                                                                 // spectrums
                                                                 // are the same
                    gg++;
                    if (gg == table.size())
                        break;
                }
                if (gg == table.size())
                    hash.put(temp, temp);
            }

        }
        long begin = System.currentTimeMillis();
        Enumeration<String> e = hash.keys(); // constructing strings of masses
                                             // from the strings of letters
                                             // proved to be consistent
        while (e.hasMoreElements()) {
            String element = e.nextElement();
            String temp = "";
            for (int q = 0; q < element.length() - 1; q++) {
                temp += tableOfMasses.massAA(element.substring(q, q + 1)) + "-";
            }
            temp += tableOfMasses.massAA(element.substring(
                    element.length() - 1, element.length()));
            result.add(temp);
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Coding back from letters to masess took "
                + (end1 - begin) + "ms");

        return result;

    }

    private void fillMasses(int localMax) {
        /*
         * iterates over found masses and changes them till all possible
         * peptides are found
         */
        if (localMax == maxMass)
            return;

        int localMaxMass = 0;
        int len = allMasses.size();
        for (int k = 0; k < len; k++) {
            if (allMasses.get(k) == null)
                continue;
            ArrayList<Integer> listOfMasses = allMasses.get(k);
            int sum = listOfMasses.get(0);
            ArrayList<Integer> dupInitMasses = (ArrayList<Integer>) initMasses
                    .clone();
            for (int t = 1; t < listOfMasses.size(); t++) {
                if (dupInitMasses.contains(listOfMasses.get(t)))
                    dupInitMasses.remove(listOfMasses.get(t));
            }
            for (int i = 0; i < dupInitMasses.size(); i++) {
                int aa = dupInitMasses.get(i);
                int newSum = sum + aa;
                if (table.contains(newSum)) {
                    ArrayList<Integer> newList = (ArrayList<Integer>) listOfMasses
                            .clone();
                    newList.set(0, newSum);
                    newList.add(aa);
                    allMasses.add(newList);
                    if (localMaxMass < newSum)
                        localMaxMass = newSum;
                    allMasses.set(k, null);
                }
            }
        }
        fillMasses(localMaxMass);
    }

    public ArrayList<String> masses() {
        return resultingStrings;
    }

    public static <E> void main(String[] args) {
        long begin = System.currentTimeMillis();
        ArrayList<Integer> table = new ArrayList<Integer>();
        Integer pep;
        try {
            Scanner sc = new Scanner(new File(
                    "/Users/alex/Downloads/dataset_22_4.txt"));
            while (sc.hasNext()) {
                pep = sc.nextInt();
                table.add(pep);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        CycloPeptideSequencing s = new CycloPeptideSequencing(table);
        for (String a : s.masses()) {
            System.out.print(a + " ");
        }

        System.out.println("");
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
    }
}
