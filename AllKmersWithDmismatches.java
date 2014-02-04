import java.util.ArrayList;
import java.util.Hashtable;

// Generates all variants of given k-mer with at most d mismatches
public class AllKmersWithDmismatches {
    private Hashtable<String, String> table;

    public AllKmersWithDmismatches(String pattern, int d) {
        table = new Hashtable<String, String>();
        put(pattern, d);
    }

    public Hashtable<String, String> outHash() {
        return table;
    }

    public String[] out() {
        return table.values().toArray(new String[table.size()]);

    }

    private void put(String string, int count) {
        this.table.put(string, string);
        if (count == 0)
            return;
        int length = string.length();
        for (int i = 0; i < length; i++) {
            if (string.charAt(i) == 'A') {
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringT, count - 1);
                put(stringC, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'T') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringC, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'C') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringG = string.substring(0, i) + 'G'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringT, count - 1);
                put(stringG, count - 1);
            } else if (string.charAt(i) == 'G') {
                String stringA = string.substring(0, i) + 'A'
                        + string.substring(i + 1);
                String stringT = string.substring(0, i) + 'T'
                        + string.substring(i + 1);
                String stringC = string.substring(0, i) + 'C'
                        + string.substring(i + 1);
                put(stringA, count - 1);
                put(stringT, count - 1);
                put(stringC, count - 1);
            }
        }
    }
}
