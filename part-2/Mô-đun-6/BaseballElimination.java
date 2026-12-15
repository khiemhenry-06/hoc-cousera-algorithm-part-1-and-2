import edu.princeton.cs.algs4.FlowEdge;
import edu.princeton.cs.algs4.FlowNetwork;
import edu.princeton.cs.algs4.FordFulkerson;
import edu.princeton.cs.algs4.In;
import java.util.ArrayList;
import java.util.HashMap;

public class BaseballElimination {
    private final String[] names;
    private final int[] wins, losses, remaining;
    private final int[][] games;
    private final HashMap<String, Integer> index = new HashMap<>();

    public BaseballElimination(String filename) {
        In in = new In(filename);
        int n = in.readInt();
        names = new String[n];
        wins = new int[n];
        losses = new int[n];
        remaining = new int[n];
        games = new int[n][n];
        for (int i = 0; i < n; i++) {
            names[i] = in.readString();
            index.put(names[i], i);
            wins[i] = in.readInt();
            losses[i] = in.readInt();
            remaining[i] = in.readInt();
            for (int j = 0; j < n; j++) games[i][j] = in.readInt();
        }
        in.close();
    }

    private int id(String team) {
        Integer i = index.get(team);
        if (i == null) throw new IllegalArgumentException("Unknown team");
        return i;
    }

    public int numberOfTeams() { return names.length; }
    public Iterable<String> teams() { return java.util.Arrays.asList(names.clone()); }
    public int wins(String team) { return wins[id(team)]; }
    public int losses(String team) { return losses[id(team)]; }
    public int remaining(String team) { return remaining[id(team)]; }
    public int against(String a, String b) { return games[id(a)][id(b)]; }

    public boolean isEliminated(String team) {
        return certificateOfElimination(team) != null;
    }

    public Iterable<String> certificateOfElimination(String team) {
        int x = id(team);
        int limit = wins[x] + remaining[x];
        int n = names.length;
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (wins[i] > limit) {
                result.add(names[i]);
                return result;
            }
        }
        int source = n;
        int sink = n + 1;
        int nextGame = n + 2;
        int count = 0;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (i != x && j != x && games[i][j] > 0) count++;
        FlowNetwork network = new FlowNetwork(nextGame + count);
        int total = 0;
        for (int i = 0; i < n; i++) {
            if (i == x) continue;
            network.addEdge(new FlowEdge(i, sink, limit - wins[i]));
            for (int j = i + 1; j < n; j++) {
                if (j == x || games[i][j] == 0) continue;
                int g = nextGame++;
                total += games[i][j];
                network.addEdge(new FlowEdge(source, g, games[i][j]));
                network.addEdge(new FlowEdge(g, i, Double.POSITIVE_INFINITY));
                network.addEdge(new FlowEdge(g, j, Double.POSITIVE_INFINITY));
            }
        }
        FordFulkerson flow = new FordFulkerson(network, source, sink);
        if (flow.value() == total) return null;
        for (int i = 0; i < n; i++)
            if (i != x && flow.inCut(i)) result.add(names[i]);
        return result;
    }

    public static void main(String[] args) {
        BaseballElimination division = new BaseballElimination(args[0]);
        for (String team : division.teams()) {
            System.out.println(team + ": " + division.certificateOfElimination(team));
        }
    }
}
