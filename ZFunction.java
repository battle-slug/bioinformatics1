public class ZFunction {
    private int[] z;

    public ZFunction(String line) {
        int len = line.length();
        z = new int[len];
        z[0] = 0;
        for (int i = 1, left = 0, right = 0; i < len; i++) {
            if (i <= right)
                z[i] = Math.min(right - i + 1, z[i - left]);
            while (i + z[i] < len && line.charAt(z[i]) == line.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }

    }

    public int[] z() {
        return z;
    }

}
