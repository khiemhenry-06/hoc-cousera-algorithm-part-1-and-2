import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Stack;

public class Solver {
    private final Node answer;

    private static class Node implements Comparable<Node> {
        private final Board board;
        private final Node previous;
        private final int moves;
        private final int priority;

        Node(Board board, Node previous) {
            this.board = board;
            this.previous = previous;
            moves = previous == null ? 0 : previous.moves + 1;
            priority = moves + board.manhattan();
        }

        public int compareTo(Node other) {
            int order = Integer.compare(priority, other.priority);
            if (order != 0) return order;
            return Integer.compare(board.manhattan(), other.board.manhattan());
        }
    }

    public Solver(Board initial) {
        if (initial == null) throw new IllegalArgumentException("Missing board");
        MinPQ<Node> original = new MinPQ<>();
        MinPQ<Node> twin = new MinPQ<>();
        original.insert(new Node(initial, null));
        twin.insert(new Node(initial.twin(), null));
        Node goal;
        while (true) {
            goal = step(original);
            if (goal != null || step(twin) != null) break;
        }
        answer = goal;
    }

    private Node step(MinPQ<Node> queue) {
        Node current = queue.delMin();
        if (current.board.isGoal()) return current;
        for (Board next : current.board.neighbors()) {
            if (current.previous == null || !next.equals(current.previous.board)) {
                queue.insert(new Node(next, current));
            }
        }
        return null;
    }

    public boolean isSolvable() {
        return answer != null;
    }

    public int moves() {
        if (answer == null) return -1;
        return answer.moves;
    }

    public Iterable<Board> solution() {
        if (answer == null) return null;
        Stack<Board> path = new Stack<>();
        for (Node current = answer; current != null; current = current.previous) {
            path.push(current.board);
        }
        return path;
    }

    public static void main(String[] args) {
        In input = new In(args[0]);
        int n = input.readInt();
        int[][] tiles = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) tiles[i][j] = input.readInt();
        }
        Solver solver = new Solver(new Board(tiles));
        if (solver.isSolvable()) {
            System.out.println("Minimum number of moves = " + solver.moves());
            for (Board board : solver.solution()) System.out.println(board);
        } else {
            System.out.println("No solution possible");
        }
    }
}