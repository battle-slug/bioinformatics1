// Generates a list with all possible k-mers

import java.util.ArrayList;

public class AllKmersBinary {
    private ArrayList<String> list;

    public AllKmersBinary(int k) {
        list = new ArrayList<String>();
        list.add("0");
        list.add("1");
        for (int i = 1; i < k; i++) {
            ArrayList<String> torem = new ArrayList<String>();
            ArrayList<String> toAdd = new ArrayList<String>();
            for (int j = 0; j < list.size(); j++) {
                String currentString = list.get(j);
                torem.add(list.get(j));
                toAdd.add(currentString + "0");
                toAdd.add(currentString + "1");
            }
            list.removeAll(torem);
            list.addAll(toAdd);
        }
    }

    public ArrayList<String> resultIt() {
        return list;
    }

    public static void main(String[] args) {
        long begin = System.currentTimeMillis();
        AllKmersBinary all = new AllKmersBinary(3);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : all.resultIt()) {
            System.out.println(a);
        }
    }
}