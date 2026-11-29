import java.util.ArrayList;
import java.util.Arrays;

public class FastCollinearPoints {
    private final ArrayList<LineSegment> found = new ArrayList<>();

    public FastCollinearPoints(Point[] points) {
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

        Point[] bySlope = sorted.clone();
        for (Point origin : sorted) {
            Arrays.sort(bySlope, origin.slopeOrder());
            int start = 1;
            while (start < bySlope.length) {
                double slope = origin.slopeTo(bySlope[start]);
                int end = start + 1;
                while (end < bySlope.length && origin.slopeTo(bySlope[end]) == slope) end++;
                if (end - start >= 3) {
                    Point min = origin;
                    Point max = origin;
                    for (int j = start; j < end; j++) {
                        if (bySlope[j].compareTo(min) < 0) min = bySlope[j];
                        if (bySlope[j].compareTo(max) > 0) max = bySlope[j];
                    }
                    if (origin.compareTo(min) == 0) found.add(new LineSegment(origin, max));
                }
                start = end;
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
        System.out.println(new FastCollinearPoints(points).numberOfSegments());
    }
}