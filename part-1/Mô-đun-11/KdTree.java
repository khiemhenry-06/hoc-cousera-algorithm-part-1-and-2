import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.RectHV;
import edu.princeton.cs.algs4.StdDraw;
import java.util.ArrayList;

public class KdTree {
    private static class Node {
        private final Point2D point;
        private final RectHV region;
        private final boolean vertical;
        private Node left;
        private Node right;

        Node(Point2D point, RectHV region, boolean vertical) {
            this.point = point;
            this.region = region;
            this.vertical = vertical;
        }

        boolean goesLeft(Point2D p) {
            if (vertical) return p.x() < point.x();
            return p.y() < point.y();
        }

        RectHV childRegion(boolean lower) {
            double xmin = region.xmin();
            double ymin = region.ymin();
            double xmax = region.xmax();
            double ymax = region.ymax();
            if (vertical) {
                if (lower) xmax = point.x();
                else xmin = point.x();
            } else {
                if (lower) ymax = point.y();
                else ymin = point.y();
            }
            return new RectHV(xmin, ymin, xmax, ymax);
        }
    }

    private Node root;
    private int count;

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return count;
    }

    public void insert(Point2D p) {
        if (p == null) throw new IllegalArgumentException();
        if (root == null) {
            root = new Node(p, new RectHV(0, 0, 1, 1), true);
            count++;
            return;
        }
        Node current = root;
        while (!current.point.equals(p)) {
            boolean lower = current.goesLeft(p);
            Node child = lower ? current.left : current.right;
            if (child == null) {
                child = new Node(p, current.childRegion(lower), !current.vertical);
                if (lower) current.left = child;
                else current.right = child;
                count++;
                return;
            }
            current = child;
        }
    }

    public boolean contains(Point2D p) {
        if (p == null) throw new IllegalArgumentException();
        Node current = root;
        while (current != null) {
            if (current.point.equals(p)) return true;
            current = current.goesLeft(p) ? current.left : current.right;
        }
        return false;
    }

    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) throw new IllegalArgumentException();
        ArrayList<Point2D> result = new ArrayList<>();
        range(root, rect, result);
        return result;
    }

    private void range(Node node, RectHV rect, ArrayList<Point2D> result) {
        if (node == null || !rect.intersects(node.region)) return;
        if (rect.contains(node.point)) result.add(node.point);
        range(node.left, rect, result);
        range(node.right, rect, result);
    }

    public Point2D nearest(Point2D p) {
        if (p == null) throw new IllegalArgumentException();
        if (root == null) return null;
        return nearest(root, p, root.point);
    }

    private Point2D nearest(Node node, Point2D p, Point2D best) {
        if (node == null) return best;
        double distance = best.distanceSquaredTo(p);
        if (node.region.distanceSquaredTo(p) >= distance) return best;
        if (node.point.distanceSquaredTo(p) < distance) best = node.point;
        if (node.goesLeft(p)) {
            best = nearest(node.left, p, best);
            return nearest(node.right, p, best);
        }
        best = nearest(node.right, p, best);
        return nearest(node.left, p, best);
    }

    public void draw() {
        draw(root);
    }

    private void draw(Node node) {
        if (node == null) return;
        double x = node.point.x();
        double y = node.point.y();
        StdDraw.setPenRadius(0.002);
        if (node.vertical) {
            StdDraw.setPenColor(StdDraw.RED);
            StdDraw.line(x, node.region.ymin(), x, node.region.ymax());
        } else {
            StdDraw.setPenColor(StdDraw.BLUE);
            StdDraw.line(node.region.xmin(), y, node.region.xmax(), y);
        }
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(0.01);
        node.point.draw();
        draw(node.left);
        draw(node.right);
    }
}