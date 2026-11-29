import java.util.Comparator;
import edu.princeton.cs.algs4.StdDraw;

public class Point implements Comparable<Point> {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw() {
        StdDraw.point(x, y);
    }

    public void drawTo(Point that) {
        StdDraw.line(x, y, that.x, that.y);
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public int compareTo(Point that) {
        int row = Integer.compare(y, that.y);
        return row == 0 ? Integer.compare(x, that.x) : row;
    }

    public double slopeTo(Point that) {
        if (x == that.x && y == that.y) return Double.NEGATIVE_INFINITY;
        if (x == that.x) return Double.POSITIVE_INFINITY;
        if (y == that.y) return +0.0;
        return (that.y - (double) y) / (that.x - (double) x);
    }

    public Comparator<Point> slopeOrder() {
        return (a, b) -> Double.compare(slopeTo(a), slopeTo(b));
    }

    public static void main(String[] args) {
        Point origin = new Point(0, 0);
        System.out.println(origin.slopeTo(new Point(2, 4)));
    }
}