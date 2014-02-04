//Reads scoring matrix

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadScoringMatrix {
    private int[][] matrix;
    private ArrayList<Character> order;

    public ReadScoringMatrix(Scanner sc) throws FileNotFoundException {

        String temp = sc.nextLine();
        String[] tempOrder = temp.split("  ");
        order = new ArrayList<Character>();
        order.add(tempOrder[1].trim().charAt(0));
        for (int i = 2; i < tempOrder.length; i++) {
            order.add(tempOrder[i].charAt(0));
        }
        matrix = new int[order.size()][order.size()];
        for (int i = 0; i < order.size(); i++) {
            sc.next();
            for (int j = 0; j < order.size(); j++) {
                int score = sc.nextInt();
                matrix[i][j] = score;
            }
        }
        sc.close();
    }

    public int[][] matrix() {
        return matrix;
    }

    public ArrayList<Character> header() {
        return order;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Documents/Bioinformatics/BLOSUM62.txt"));
        ReadScoringMatrix s = new ReadScoringMatrix(sc);

        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
    }
}
