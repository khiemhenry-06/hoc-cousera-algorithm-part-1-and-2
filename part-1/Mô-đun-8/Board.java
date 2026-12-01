import java.util.ArrayList;

public class Board {
    private final int n;
    private final char[] tiles;
    private final int blank;
    private final int hamming;
    private final int manhattan;

    public Board(int[][] tiles) {
        this(tiles.length, flatten(tiles));
    }

    private static char[] flatten(int[][] rows) {
        int n = rows.length;
        char[] result = new char[n * n];
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                result[row * n + col] = (char) rows[row][col];
            }
        }
        return result;
    }

    private Board(int size, char[] values) {
        n = size;
        tiles = values;
        int empty = 0;
        int wrong = 0;
        int distance = 0;
        for (int i = 0; i < tiles.length; i++) {
            int value = tiles[i];
            if (value == 0) {
                empty = i;
            } else {
                int goal = value - 1;
                if (goal != i) wrong++;
                distance += Math.abs(i / n - goal / n) + Math.abs(i % n - goal % n);
            }
        }
        blank = empty;
        hamming = wrong;
        manhattan = distance;
    }

    public int dimension() {
        return n;
    }

    public int hamming() {
        return hamming;
    }

    public int manhattan() {
        return manhattan;
    }

    public boolean isGoal() {
        return hamming == 0;
    }

    public boolean equals(Object other) {
        if (other == this) return true;
        if (other == null || other.getClass() != getClass()) return false;
        Board that = (Board) other;
        if (n != that.n) return false;
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i] != that.tiles[i]) return false;
        }
        return true;
    }

    private Board swap(int a, int b) {
        char[] copy = tiles.clone();
        copy[a] = tiles[b];
        copy[b] = tiles[a];
        return new Board(n, copy);
    }

    public Board twin() {
        int a = 0;
        int b = 1;
        if (blank == a || blank == b) {
            a = n;
            b = n + 1;
        }
        return swap(a, b);
    }

    public Iterable<Board> neighbors() {
        ArrayList<Board> result = new ArrayList<>();
        int row = blank / n;
        int col = blank % n;
        if (row > 0) result.add(swap(blank, blank - n));
        if (row + 1 < n) result.add(swap(blank, blank + n));
        if (col > 0) result.add(swap(blank, blank - 1));
        if (col + 1 < n) result.add(swap(blank, blank + 1));
        return result;
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(n).append('\n');
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i] < 10) result.append(' ');
            result.append((int) tiles[i]).append(' ');
            if ((i + 1) % n == 0) result.append('\n');
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Board board = new Board(new int[][] { { 1, 2 }, { 0, 3 } });
        System.out.println(board);
        for (Board next : board.neighbors()) System.out.println(next);
    }
}