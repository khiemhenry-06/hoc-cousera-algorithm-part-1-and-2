import java.util.HashSet;

public class BoggleSolver {
    private static class Node {
        private final Node[] next = new Node[26];
        private String word;
    }
    private final Node root = new Node();

    public BoggleSolver(String[] dictionary) {
        for (String word : dictionary) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                int k = word.charAt(i) - 'A';
                if (node.next[k] == null) node.next[k] = new Node();
                node = node.next[k];
            }
            node.word = word;
        }
    }
    public Iterable<String> getAllValidWords(BoggleBoard board) {
        HashSet<String> found = new HashSet<>();
        boolean[][] used = new boolean[board.rows()][board.cols()];
        for (int r = 0; r < board.rows(); r++)
            for (int c = 0; c < board.cols(); c++)
                search(board, r, c, root, used, found);
        return found;
    }
    private void search(BoggleBoard board, int r, int c, Node node,
                        boolean[][] used, HashSet<String> found) {
        char letter = board.getLetter(r, c);
        node = node.next[letter - 'A'];
        if (letter == 'Q' && node != null) node = node.next['U' - 'A'];
        if (node == null) return;
        if (node.word != null && node.word.length() >= 3) found.add(node.word);
        used[r][c] = true;
        for (int y = Math.max(0,r-1); y <= Math.min(board.rows()-1,r+1); y++)
            for (int x = Math.max(0,c-1); x <= Math.min(board.cols()-1,c+1); x++)
                if (!used[y][x]) search(board,y,x,node,used,found);
        used[r][c] = false;
    }
    public int scoreOf(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            node = node.next[word.charAt(i) - 'A'];
            if (node == null) return 0;
        }
        int n = word.length();
        if (node.word == null || n < 3) return 0;
        if (n <= 4) return 1;
        if (n == 5) return 2;
        if (n == 6) return 3;
        if (n == 7) return 5;
        return 11;
    }
    public static void main(String[] args) {
        edu.princeton.cs.algs4.In in = new edu.princeton.cs.algs4.In(args[0]);
        BoggleSolver solver = new BoggleSolver(in.readAllStrings());
        int score = 0;
        for (String word : solver.getAllValidWords(new BoggleBoard(args[1])))
            score += solver.scoreOf(word);
        System.out.println(score);
    }
}
