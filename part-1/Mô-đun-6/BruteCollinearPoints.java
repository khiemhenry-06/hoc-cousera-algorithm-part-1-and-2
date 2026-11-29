import java.util.ArrayList;
import java.util.Arrays;

public class BruteCollinearPoints {
    private final ArrayList<LineSegment> found = new ArrayList<>();

    public BruteCollinearPoints(Point[] points) {
        if (points == null) throw new IllegalArgumentException("null array");
        Point[] sorted = points.clone();
        for (Point p : sorted) {
            if (p == null) throw new IllegalArgumentException("null point");
        }
        Arrays.sort(sorted);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i - 1].compareTo(sorted[i]) == 0)
                throw new IllegalArgumentException("duplicate point");
        }

        int n = sorted.length;
        for (int a = 0; a < n - 3; a++) {
            for (int b = a + 1; b < n - 2; b++) {
                double slope = sorted[a].slopeTo(sorted[b]);
                for (int c = b + 1; c < n - 1; c++) {
                    if (sorted[a].slopeTo(sorted[c]) != slope) continue;
                    for (int d = c + 1; d < n; d++) {
                        if (sorted[a].slopeTo(sorted[d]) == slope)
                            found.add(new LineSegment(sorted[a], sorted[d]));
                    }
                }
            }
        }
    }

    public int numberOfSegments() {
        return found.size();
    }

    public LineSegment[] segments() {
        return found.toArray(new LineSegment[0]);
    }

    public static void main(String[] args) {
        Point[] points = { new Point(0, 0), new Point(1, 1),
                           new Point(2, 2), new Point(3, 3) };
        System.out.println(new BruteCollinearPoints(points).numberOfSegments());
    }
}