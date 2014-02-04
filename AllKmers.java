// Generates a list with all possible k-mers

import java.util.ArrayList;

public class AllKmers {
    private ArrayList<String> list;

    public AllKmers(int k) {
        list = new ArrayList<String>();
        list.add("A");
        list.add("C");
        list.add("T");
        list.add("G");
        for (int i = 1; i < k; i++) {
            ArrayList<String> torem = new ArrayList<String>();
            ArrayList<String> toAdd = new ArrayList<String>();
            for (int j = 0; j < list.size(); j++) {
                String currentString = list.get(j);
                torem.add(list.get(j));
                toAdd.add(currentString + "A");
                toAdd.add(currentString + "C");
                toAdd.add(currentString + "G");
                toAdd.add(currentString + "T");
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
        AllKmers all = new AllKmers(12);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1 - begin) + "ms");
        for (String a : all.resultIt()) {
            System.out.println(a);
        }
    }
}