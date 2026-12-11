import edu.princeton.cs.algs4.In;

public class Outcast {
    private final WordNet net;

    public Outcast(WordNet wordnet) {
        if (wordnet == null) throw new IllegalArgumentException();
        net = wordnet;
    }

    public String outcast(String[] nouns) {
        long[] totals = new long[nouns.length];
        for (int i = 0; i < nouns.length; i++) {
            for (int j = i + 1; j < nouns.length; j++) {
                int distance = net.distance(nouns[i], nouns[j]);
                totals[i] += distance;
                totals[j] += distance;
            }
        }
        int best = 0;
        for (int i = 1; i < nouns.length; i++) {
            if (totals[i] > totals[best]) best = i;
        }
        return nouns[best];
    }

    public static void main(String[] args) {
        Outcast finder = new Outcast(new WordNet(args[0], args[1]));
        for (int i = 2; i < args.length; i++) {
            System.out.println(args[i] + ": " + finder.outcast(new In(args[i]).readAllStrings()));
        }
    }
}
