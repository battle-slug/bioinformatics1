/*
 * The workhorse of peptide sequencing is the mass spectrometer, 
 * an expensive molecular scale that shatters molecules into pieces 
 * and then weighs the resulting fragments. The mass spectrometer measures the mass 
 * of a molecule in daltons (Da); 1 Da is approximately equal to the mass of a single 
 * nuclear particle (i.e., a proton or neutron). We will approximate the mass of 
 * a molecule by simply adding the number of protons and neutrons found in the molecule's 
 * constituent atoms, which yields the molecule's integer mass. For example, the amino 
 * acid Gly, which has chemical formula C2H3ON, has integer mass 57 (2*12 + 3*1 + 1*16 + 1*14 = 57). 
 * Yet 1 Da is not exactly equal to the mass of a proton/neutron, and we may need to account for 
 * different naturally occurring isotopes of each atom when weighing a molecule (see DETOUR: Molecular Mass). 
 * As a result, amino acids typically have non-integer masses (e.g., Gly has total mass equal to approximately 57.02 Da);
 *  for simplicity, however, we will work with the integer mass table given below.
 */

import java.util.Hashtable;

public class IntegralMassTable {
    Hashtable<String, Integer> table;
    Hashtable<Integer, String> table2;

    public IntegralMassTable() {
        table = new Hashtable<String, Integer>();
        table2 = new Hashtable<Integer, String>();
        In in = new In(
                "/Users/alex/Documents/Bioinformatics/integer_mass_table.txt");
        while (in.hasNextLine()) {
            String line = in.readLine();
            String key = line.substring(0, 1);
            int mass = Integer.parseInt(line.substring(2));
            table.put(key, mass);
            table2.put(mass, key);
        }
        in.close();
    }

    public String[] allAA() {
        return table2.values().toArray(new String[18]);
    }

    public Integer[] allMasses() {
        return table2.keySet().toArray(new Integer[table2.size()]);
    }

    public int massAA(String line) { // returns mass of 1 amino acid
        return table.get(line);
    }

    public String nameByMass(int mass) { // returns name of peptide by mass, for
                                         // I/L and K/Q returns only one letter
                                         // for each because masses are the same
        return table2.get(mass);
    }

    public boolean contains(int mass) {
        return table2.containsKey(mass);
    }

    public int massPeptide(String line) { // returns mass of peptide
        int sum = 0;
        for (int i = 0; i < line.length(); i++) {
            sum += massAA(line.substring(i, i + 1));
        }
        return sum;
    }

    public static <E> void main(String[] args) {
        IntegralMassTable s = new IntegralMassTable();
        for (int i : s.allMasses()) {
            System.out.println(i + " ");
        }
        System.out.println(s.nameByMass(71));
    }
}
