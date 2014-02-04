
import java.util.Hashtable;
import java.util.ArrayList;

// returns a database of all patterns of given length k in the string with amounts oft src.Entry;

public class Database {
    private Hashtable<String, Entry> table;
    private int t;
    private ArrayList<Entry> result;

    public Database(String string, int k, int t) {
        this.t = t;
        table = new Hashtable<String, Entry>();
        for (int i = 0; i < string.length() - k + 1; i++) {
            put(string.substring(i, i + k));
        }
        result();
    }

    public void put(String string) {
        if (!table.isEmpty()) {

            if (get(string) != null) {
                Entry temp = table.get(string);
                table.remove(string);
                table.put(string, new Entry(string, temp.amount() + 1));
            } else {
                table.put(string, new Entry(string, 1));
            }
        } else
            table.put(string, new Entry(string, 1));

    }

    public Entry get(String string) {
        return (Entry) table.get(string);
    }

    private void result() {
        Entry[] x = (Entry[]) table.values().toArray(new Entry[table.size()]);
        int fq = t;
        int len = x.length;
        this.result = new ArrayList<Entry>();
        for (int i = 0; i < len; i++) {
            if (x[i].amount() >= fq)
                result.add(x[i]);
        }
    }

    public ArrayList<Entry> getAll() {
        return result;
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/stepic_dataset.txt");
        int t = 2; // the least number of occurrences to be returned
        String line = in.readLine();
        int k = in.readInt();
        in.close();
        Database base = new Database(line, k, t);
        ArrayList<Entry> a = base.getAll();
        for (Entry i : a) {
            System.out.print(i.string() + " ");
        }
    }

}
