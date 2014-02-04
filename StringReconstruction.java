import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class StringReconstruction {
    private String string;

    public StringReconstruction(Scanner sc) {
        EulerianPath s = new EulerianPath(sc);
        String[] output = s.path();
        string = output[0];
        for (int i = 1; i < output.length; i++) {
            String a = output[i];
            string += a.substring(a.length() - 1);
        }
    }

    public StringReconstruction(ArrayList<String> Dna) {
        EulerianPath s = new EulerianPath(Dna);
        String[] output = s.path();
        string = output[0];
        for (int i = 1; i < output.length; i++) {
            String a = output[i];
            string += a.substring(a.length() - 1);
        }
    }

    public String output() {
        return string;
    }

    public static void main(String[] args) throws FileNotFoundException {
        long begin = System.currentTimeMillis();
        Scanner sc = new Scanner(new File(
                "/Users/alex/Downloads/dataset_57_6.txt"));
        StringReconstruction s = new StringReconstruction(sc);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        System.out.println(s.output());
    }
}
