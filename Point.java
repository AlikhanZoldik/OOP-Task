public class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point dest) {
        double dx = dest.x - x;
        double dy = dest.y - y;
        return Math.hypot(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}


