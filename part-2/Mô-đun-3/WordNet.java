import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.TopologicalX;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordNet {
    private final Map<String, List<Integer>> ids = new HashMap<>();
    private final List<String> groups = new ArrayList<>();
    private final SAP paths;

    public WordNet(String synsets, String hypernyms) {
        if (synsets == null || hypernyms == null) throw new IllegalArgumentException();
        In in = new In(synsets);
        while (in.hasNextLine()) {
            String[] row = in.readLine().split(",", 3);
            int id = Integer.parseInt(row[0]);
            while (groups.size() <= id) groups.add(null);
            groups.set(id, row[1]);
            for (String noun : row[1].split(" ")) {
                ids.computeIfAbsent(noun, key -> new ArrayList<>()).add(id);
            }
        }
        in.close();
        Digraph graph = new Digraph(groups.size());
        in = new In(hypernyms);
        while (in.hasNextLine()) {
            String[] row = in.readLine().split(",");
            int child = Integer.parseInt(row[0]);
            for (int i = 1; i < row.length; i++) graph.addEdge(child, Integer.parseInt(row[i]));
        }
        in.close();
        int roots = 0;
        for (int v = 0; v < graph.V(); v++) {
            if (graph.outdegree(v) == 0) roots++;
        }
        if (roots != 1 || !new TopologicalX(graph).hasOrder()) throw new IllegalArgumentException();
        paths = new SAP(graph);
    }

    public Iterable<String> nouns() {
        return Collections.unmodifiableSet(ids.keySet());
    }

    public boolean isNoun(String word) {
        if (word == null) throw new IllegalArgumentException();
        return ids.containsKey(word);
    }

    private List<Integer> meanings(String noun) {
        if (!isNoun(noun)) throw new IllegalArgumentException();
        return ids.get(noun);
    }

    public int distance(String nounA, String nounB) {
        return paths.length(meanings(nounA), meanings(nounB));
    }

    public String sap(String nounA, String nounB) {
        return groups.get(paths.ancestor(meanings(nounA), meanings(nounB)));
    }

    public static void main(String[] args) {
        WordNet net = new WordNet(args[0], args[1]);
        System.out.println(net.sap(args[2], args[3]));
        System.out.println(net.distance(args[2], args[3]));
    }
}
