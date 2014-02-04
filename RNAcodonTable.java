
import java.util.Hashtable;

public class RNAcodonTable {
    private Hashtable<String, String> rnaToProtein;

    public RNAcodonTable() {
        rnaToProtein = new Hashtable<String, String>();
        In in = new In(
                "/Users/alex/Documents/Bioinformatics/RNA_codon_table_1.txt");
        while (in.hasNextLine()) {
            String line = in.readLine();
            if (line.length() == 5) {
                rnaToProtein.put(line.substring(0, 3), line.substring(4, 5));
            } else {
                rnaToProtein.put(line.substring(0, 3), "*");
            }
        }
        in.close();
    }

    public Hashtable<String, String> rnaToProtein() {
        return rnaToProtein;
    }
}
