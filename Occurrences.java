import java.util.ArrayList;

// Returns an array with all positions of the first symbol of all 'given pattern' occurrences in the given string 

public class Occurrences {
    ArrayList<Integer> a = new ArrayList<Integer>();

    public Occurrences(String string, String pattern) {
        int len = string.length() - pattern.length() + 1;
        int plen = pattern.length();
        for (int i = 0; i < len; i++) {
            if (string.substring(i, i + plen).equals(pattern)) {
                this.a.add(i);
            }
        }
    }

    public int[] occurrences() {
        int[] arr = new int[this.a.size()];
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            arr[i] = a.get(i);
        }
        return arr;
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/Vibrio_cholerae.txt");
        String pattern = in.readLine();
        String line = in.readLine();
        in.close();
        // System.out.println(line+k);
        Occurrences base = new Occurrences(line, pattern);

        int[] a = base.occurrences();
        int len = a.length;
        for (int i = 0; i < len; i++) {
            System.out.print(a[i]);
            if (i < len - 1)
                System.out.print(" ");
        }

    }

}
