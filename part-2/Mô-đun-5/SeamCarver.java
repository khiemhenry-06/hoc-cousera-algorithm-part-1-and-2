import edu.princeton.cs.algs4.Picture;

public class SeamCarver {
    private Picture image;

    public SeamCarver(Picture picture) {
        if (picture == null) throw new IllegalArgumentException();
        image = new Picture(picture);
    }

    public Picture picture() {
        return new Picture(image);
    }

    public int width() {
        return image.width();
    }

    public int height() {
        return image.height();
    }

    private static int difference(int a, int b) {
        int red = ((a >> 16) & 255) - ((b >> 16) & 255);
        int green = ((a >> 8) & 255) - ((b >> 8) & 255);
        int blue = (a & 255) - (b & 255);
        return red * red + green * green + blue * blue;
    }

    public double energy(int x, int y) {
        if (x < 0 || y < 0 || x >= width() || y >= height())
            throw new IllegalArgumentException();
        if (x == 0 || y == 0 || x == width() - 1 || y == height() - 1)
            return 1000.0;
        int dx = difference(image.get(x - 1, y).getRGB(), image.get(x + 1, y).getRGB());
        int dy = difference(image.get(x, y - 1).getRGB(), image.get(x, y + 1).getRGB());
        return Math.sqrt(dx + dy);
    }

    public int[] findHorizontalSeam() {
        return findSeam(false);
    }

    public int[] findVerticalSeam() {
        return findSeam(true);
    }

    private int[] findSeam(boolean vertical) {
        int steps = vertical ? height() : width();
        int size = vertical ? width() : height();
        int[][] parent = new int[steps][size];
        double[] previous = new double[size];
        for (int step = 0; step < steps; step++) {
            double[] current = new double[size];
            for (int i = 0; i < size; i++) {
                int best = i;
                if (i > 0 && previous[i - 1] < previous[best]) best = i - 1;
                if (i + 1 < size && previous[i + 1] < previous[best]) best = i + 1;
                parent[step][i] = best;
                double cost = vertical ? energy(i, step) : energy(step, i);
                current[i] = previous[best] + cost;
            }
            previous = current;
        }
        int end = 0;
        for (int i = 1; i < size; i++) {
            if (previous[i] < previous[end]) end = i;
        }
        int[] seam = new int[steps];
        for (int step = steps - 1; step >= 0; step--) {
            seam[step] = end;
            end = parent[step][end];
        }
        return seam;
    }

    private static void validate(int[] seam, int steps, int size) {
        if (seam == null || seam.length != steps || size <= 1)
            throw new IllegalArgumentException();
        for (int i = 0; i < steps; i++) {
            if (seam[i] < 0 || seam[i] >= size) throw new IllegalArgumentException();
            if (i > 0 && Math.abs(seam[i] - seam[i - 1]) > 1)
                throw new IllegalArgumentException();
        }
    }

    public void removeVerticalSeam(int[] seam) {
        validate(seam, height(), width());
        Picture result = new Picture(width() - 1, height());
        for (int y = 0; y < height(); y++) {
            for (int x = 0; x < result.width(); x++) {
                int oldX = x < seam[y] ? x : x + 1;
                result.set(x, y, image.get(oldX, y));
            }
        }
        image = result;
    }

    public void removeHorizontalSeam(int[] seam) {
        validate(seam, width(), height());
        Picture result = new Picture(width(), height() - 1);
        for (int x = 0; x < width(); x++) {
            for (int y = 0; y < result.height(); y++) {
                int oldY = y < seam[x] ? y : y + 1;
                result.set(x, y, image.get(x, oldY));
            }
        }
        image = result;
    }

    public static void main(String[] args) {
        SeamCarver carver = new SeamCarver(new Picture(args[0]));
        carver.removeVerticalSeam(carver.findVerticalSeam());
        carver.removeHorizontalSeam(carver.findHorizontalSeam());
        carver.picture().save(args[1]);
    }
}
