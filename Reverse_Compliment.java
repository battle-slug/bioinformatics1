// returns reverse (i.e. the first position in the string becomes the last position in the result) 
// compliment of given string basing on the rule A=>T; T=>A; C=>G; G=>C ("=>" = "becomes")

/*
 * Reverse Complement Problem: Take the reverse complement of a string.
 Input: A DNA string Pattern.
 Output: Pattern, the reverse complement of Pattern.

 CODE CHALLENGE: Solve the Reverse Complement Problem.

 Sample Input:
 AAAACCCGGT

 Sample Output:
 ACCGGGTTTT
 */
public class Reverse_Compliment {
    private String string;

    public Reverse_Compliment(String string) {
        int len = string.length();
        this.string = "";
        // if (string.charAt(len-1) == 'A' ) this.string = "T";
        // if (string.charAt(len-1) == 'T' ) this.string = "A";
        // if (string.charAt(len-1) == 'C' ) this.string = "G";
        // if (string.charAt(len-1) == 'G' ) this.string = "C";

        for (int i = len - 1; i >= 0; i--) {
            if (string.isEmpty()) {
                if (string.charAt(i) == 'A')
                    this.string = "T";
                if (string.charAt(i) == 'T')
                    this.string = "A";
                if (string.charAt(i) == 'C')
                    this.string = "G";
                if (string.charAt(i) == 'G')
                    this.string = "C";
            } else {
                if (string.charAt(i) == 'A')
                    this.string = this.string + 'T';
                if (string.charAt(i) == 'T')
                    this.string = this.string + 'A';
                if (string.charAt(i) == 'C')
                    this.string = this.string + 'G';
                if (string.charAt(i) == 'G')
                    this.string = this.string + 'C';
            }
        }
    }

    public String string() {
        return this.string;
    }

    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/stepic_dataset.txt");
        String line = in.readLine();
        in.close();
        String a = new Reverse_Compliment(line).string();
        System.out.println(a);
    }
}
