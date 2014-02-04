import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ChangeProblem {
    private int[] MinNumCoins;
    private int sum;

    public ChangeProblem(int sum1, ArrayList<Integer> coins) {
        System.out.println(coins);
        sum = sum1;
        MinNumCoins = new int[sum + 1];
        MinNumCoins[0] = 0;
        for (int m = 1; m <= sum; m++) {
            MinNumCoins[m] = Integer.MAX_VALUE;
            for (int i = 0; i < coins.size(); i++) {
                int coinI = coins.get(i);
                if (m >= coinI) {
                    if (MinNumCoins[m - coinI] + 1 < MinNumCoins[m]) {
                        MinNumCoins[m] = MinNumCoins[m - coinI] + 1;
                    }
                }
                System.out.println(m + " " + MinNumCoins[m]);
            }
        }
    }

    public int m() {
        return MinNumCoins[sum];
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        ArrayList<Integer> coins = new ArrayList<Integer>();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_71_8-3.txt"));
        int sum = sc.nextInt();
        // String AA = sc.nextLine();
        String coinSeq = sc.nextLine();
        coinSeq = sc.nextLine();
        String[] tempCoins = coinSeq.split(",");
        for (String a : tempCoins) {
            coins.add(Integer.parseInt(a));
        }
        sc.close();
        ChangeProblem s = new ChangeProblem(sum, coins);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.m());
    }
}
