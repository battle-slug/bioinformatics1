import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/*
 CODE CHALLENGE: Implement GREEDYSORTING.
 Input: A permutation P.
 Output: The sequence of permutations corresponding to applying GREEDYSORTING to P, ending with
 the identity permutation.

 Sample Input:
 (-3 +4 +1 +5 -2)

 Sample Output:
 (-1 -4 +3 +5 -2)
 (+1 -4 +3 +5 -2)
 (+1 +2 -5 -3 +4)
 (+1 +2 +3 +5 +4)
 (+1 +2 +3 -4 -5)
 (+1 +2 +3 +4 -5)
 (+1 +2 +3 +4 +5)


 add dataset:
 Input:
 (+1 +2 -6 -5 -4 +3 -10 -9 -8 -7)

 Output:
 (+1 +2 -3 +4 +5 +6 -10 -9 -8 -7)
 (+1 +2 +3 +4 +5 +6 -10 -9 -8 -7)
 (+1 +2 +3 +4 +5 +6 +7 +8 +9 +10)
 */

public class GreedySorting {
    private int[] set;
    private ArrayList<String> allStrings;

    public GreedySorting(String string) {
        String temp1 = string.substring(1, string.length() - 1);
        String[] temp2 = temp1.split(" ");
        set = new int[temp2.length];
        allStrings = new ArrayList<String>();
        for (int i = 0; i < temp2.length; i++) {
            set[i] = Integer.parseInt(temp2[i]);
        }

        for (int i = 0; i < set.length; i++) {
            for (int j = i; j < set.length; j++) {
                if (set[j] == i + 1 || set[j] * (-1) == i + 1) {
                    if (j != i) {
                        int u = j;
                        for (int t = i; t <= u; t++) {
                            int temp = set[t];
                            set[t] = set[u] * (-1);
                            set[u] = temp * (-1);
                            u--;
                        }

                        StringBuilder tempString = new StringBuilder();
                        tempString.append("(");
                        for (int k = 0; k < set.length - 1; k++) {
                            if (set[k] > 0)
                                tempString.append("+" + set[k] + " ");
                            else
                                tempString.append(set[k] + " ");

                        }

                        if (set[set.length - 1] > 0)
                            tempString.append("+" + set[set.length - 1] + ")");
                        else
                            tempString.append(set[set.length - 1] + ")");
                        allStrings.add(tempString.toString());
                        if (set[i] < 0) {
                            set[i] *= (-1);
                            StringBuilder tempString2 = new StringBuilder();
                            tempString2.append("(");
                            for (int k = 0; k < set.length - 1; k++) {
                                if (set[k] > 0)
                                    tempString2.append("+" + set[k] + " ");
                                else
                                    tempString2.append(set[k] + " ");
                            }
                            if (set[set.length - 1] > 0)
                                tempString2.append("+" + set[set.length - 1]
                                        + ")");
                            else
                                tempString2.append(set[set.length - 1] + ")");
                            allStrings.add(tempString2.toString());
                        }
                        continue;
                    } else if (j == i) {
                        if (set[j] < 0) {
                            set[j] *= (-1);
                            StringBuilder tempString2 = new StringBuilder();
                            tempString2.append("(");
                            for (int k = 0; k < set.length - 1; k++) {
                                if (set[k] > 0)
                                    tempString2.append("+" + set[k] + " ");
                                else
                                    tempString2.append(set[k] + " ");
                            }
                            if (set[set.length - 1] > 0)
                                tempString2.append("+" + set[set.length - 1]
                                        + ")");
                            else
                                tempString2.append(set[set.length - 1] + ")");
                            allStrings.add(tempString2.toString());
                        }
                        continue;
                    }

                }
            }
        }
    }

    public ArrayList<String> result() {
        return allStrings;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_87_2-3.txt"));
        String string = sc.nextLine();
        sc.close();
        GreedySorting s = new GreedySorting(string);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        ArrayList<String> result = s.result();
        for (String a : result) {
            System.out.println(a);
        }
        System.out.println(result.size());

    }
}
