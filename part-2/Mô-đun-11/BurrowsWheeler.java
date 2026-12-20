import edu.princeton.cs.algs4.BinaryStdIn;
import edu.princeton.cs.algs4.BinaryStdOut;

public class BurrowsWheeler {
    public static void transform() {
        String s = BinaryStdIn.isEmpty() ? "" : BinaryStdIn.readString();
        CircularSuffixArray suffixes = new CircularSuffixArray(s);
        int n = s.length();
        int first = 0;
        while (first < n && suffixes.index(first) != 0) first++;
        BinaryStdOut.write(first);
        for (int i = 0; i < n; i++) {
            int start = suffixes.index(i);
            BinaryStdOut.write(s.charAt(start == 0 ? n - 1 : start - 1));
        }
        BinaryStdOut.close();
    }

    public static void inverseTransform() {
        int first = BinaryStdIn.readInt();
        String last = BinaryStdIn.isEmpty() ? "" : BinaryStdIn.readString();
        int[] count = new int[257];
        int[] next = new int[last.length()];
        for (int i = 0; i < last.length(); i++) count[last.charAt(i) + 1]++;
        for (int c = 0; c < 256; c++) count[c + 1] += count[c];
        for (int i = 0; i < last.length(); i++) next[count[last.charAt(i)]++] = i;
        int row = first;
        for (int i = 0; i < last.length(); i++) {
            row = next[row];
            BinaryStdOut.write(last.charAt(row));
        }
        BinaryStdOut.close();
    }

    public static void main(String[] args) {
        if (args.length != 1) throw new IllegalArgumentException();
        if (args[0].equals("-")) transform();
        else if (args[0].equals("+")) inverseTransform();
        else throw new IllegalArgumentException();
    }
}
