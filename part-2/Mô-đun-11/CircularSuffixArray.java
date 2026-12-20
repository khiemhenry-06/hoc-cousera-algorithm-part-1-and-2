import java.util.Arrays;

public class CircularSuffixArray {
    private final Integer[] order;

    public CircularSuffixArray(String s) {
        if (s == null) throw new IllegalArgumentException();
        int n = s.length();
        order = new Integer[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
            rank[i] = s.charAt(i);
        }
        for (int width = 1; width < n; width *= 2) {
            final int step = width;
            final int[] old = rank;
            java.util.Comparator<Integer> byPair = (i, j) -> {
                int cmp = Integer.compare(old[i], old[j]);
                if (cmp != 0) return cmp;
                return Integer.compare(old[(i + step) % n], old[(j + step) % n]);
            };
            Arrays.sort(order, byPair);
            rank = new int[n];
            for (int i = 1; i < n; i++) {
                int change = byPair.compare(order[i - 1], order[i]) == 0 ? 0 : 1;
                rank[order[i]] = rank[order[i - 1]] + change;
            }
            if (rank[order[n - 1]] == n - 1 || width >= n - width) break;
        }
    }

    public int length() {
        return order.length;
    }

    public int index(int i) {
        if (i < 0 || i >= length()) throw new IllegalArgumentException();
        return order[i];
    }

    public static void main(String[] args) {
        CircularSuffixArray suffixes = new CircularSuffixArray("ABRACADABRA!");
        for (int i = 0; i < suffixes.length(); i++)
            System.out.println(suffixes.index(i));
    }
}
