import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;

public class SAP {
    private final Digraph graph;

    public SAP(Digraph g) {
        if (g == null) throw new IllegalArgumentException();
        graph = new Digraph(g);
    }

    private int[] distances(Iterable<Integer> sources) {
        if (sources == null) throw new IllegalArgumentException();
        int[] dist = new int[graph.V()];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (Integer v : sources) {
            if (v == null || v < 0 || v >= graph.V()) throw new IllegalArgumentException();
            if (dist[v] == -1) {
                dist[v] = 0;
                queue.add(v);
            }
        }
        while (!queue.isEmpty()) {
            int v = queue.remove();
            for (int w : graph.adj(v)) {
                if (dist[w] == -1) {
                    dist[w] = dist[v] + 1;
                    queue.add(w);
                }
            }
        }
        return dist;
    }

    private int search(Iterable<Integer> v, Iterable<Integer> w, boolean returnLength) {
        int[] a = distances(v);
        int[] b = distances(w);
        int best = -1;
        int ancestor = -1;
        for (int i = 0; i < graph.V(); i++) {
            if (a[i] < 0 || b[i] < 0) continue;
            int sum = a[i] + b[i];
            if (best == -1 || sum < best) {
                best = sum;
                ancestor = i;
            }
        }
        return returnLength ? best : ancestor;
    }

    public int length(int v, int w) {
        return length(Collections.singletonList(v), Collections.singletonList(w));
    }

    public int ancestor(int v, int w) {
        return ancestor(Collections.singletonList(v), Collections.singletonList(w));
    }

    public int length(Iterable<Integer> v, Iterable<Integer> w) {
        return search(v, w, true);
    }

    public int ancestor(Iterable<Integer> v, Iterable<Integer> w) {
        return search(v, w, false);
    }

    public static void main(String[] args) {
        SAP sap = new SAP(new Digraph(new In(args[0])));
        while (!StdIn.isEmpty()) {
            int v = StdIn.readInt();
            int w = StdIn.readInt();
            System.out.printf("length = %d, ancestor = %d%n", sap.length(v, w), sap.ancestor(v, w));
        }
    }
}
