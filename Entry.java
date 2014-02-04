
import java.util.Comparator;

public class Entry implements Comparable<Entry> {

    // public final Comparator<Entry> BY_STRING = new ByString();
    public final Comparator<Entry> BY_AMOUNT = new ByAmount();

    private String subString; // pattern
    private int amountInTheString; // amount of ocurencies of the pattern in the
                                   // string

    public Entry(String substring, int amount) {
        this.subString = substring;
        this.amountInTheString = amount;
    }

    private static class ByAmount implements Comparator<Entry> {
        public int compare(Entry p, Entry q) {
            if (p.amountInTheString > q.amountInTheString)
                return 1;
            if (p.amountInTheString < q.amountInTheString)
                return -1;
            return 0;
        }
    }

    public int compareTo(Entry that) {
        if (this.amountInTheString > that.amountInTheString)
            return 1;
        if (this.amountInTheString < that.amountInTheString)
            return -1;
        return 0;
    }

    public String string() {
        return this.subString;
    }

    public int amount() {
        return this.amountInTheString;
    }

    public String toString() {
        return this.subString + " " + this.amountInTheString;
    }

    public boolean equals(Entry that) {
        if (this.subString == that.subString)
            return true;
        return false;
    }

}
