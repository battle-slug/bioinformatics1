public class DNA2RNA {
    private String string;

    public DNA2RNA(String line) {
        int len = line.length();
        string = "";
        for (int i = 0; i < len; i++) {
            if (line.charAt(i) == 'T')
                string += 'U';
            else
                string += line.charAt(i);
        }
    }

    public String RNA() {
        return string;
    }
}
