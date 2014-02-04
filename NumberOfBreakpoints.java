/*
 * Number of Breakpoints Problem: Find the number of breakpoints in a permutation.
     Input: A permutation P.
     Output: The number of breakpoints in P.

CODE CHALLENGE: Solve the Number of Breakpoints Problem.

Sample Input:
     (+3 +4 +5 -12 -8 -7 -6 +1 +2 +10 +9 -11 +13 +14)

Sample Output:
     8
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NumberOfBreakpoints {
    private int[] set;
    private int number;

    public NumberOfBreakpoints(String string) {
        String temp1 = string.substring(1, string.length() - 1);
        String[] temp2 = temp1.split(" ");
        set = new int[temp2.length];
        number = 0;
        for (int i = 0; i < temp2.length; i++) {
            set[i] = Integer.parseInt(temp2[i]);
        }
        for (int i = 0; i < set.length - 1; i++) {
            if (set[i] + 1 != set[i + 1])
                number++;
        }
        if (set[0] != 1)
            number++;
        if (set[set.length - 1] != set.length)
            number++;

    }

    public int number() {
        return number;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_88_1.txt"));
        String string = sc.nextLine();
        sc.close();
        NumberOfBreakpoints s = new NumberOfBreakpoints(string);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.number());

    }
}
