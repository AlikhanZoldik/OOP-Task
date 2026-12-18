import java.util.ArrayList;
import java.util.List;

public class Shape {
    private final List<Point> points = new ArrayList<>();

    public int getPointCount() {
        return points.size();
    }

    public void addPoint(Point point) {
        points.add(point);
    }
    public double calculatePerimeter() {
        if (points.size() < 2) return 0.0;
        double perimeter = 0.0;
        for (int i = 0; i < points.size(); i++) {
            perimeter += points.get(i).distance(points.get((i + 1) % points.size()));
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() < 2) return 0.0;
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        if (points.size() < 2) return 0.0;
        double longest = 0.0;
        for (int i = 0; i < points.size(); i++) {
            longest = Math.max(longest,
                    points.get(i).distance(points.get((i + 1) % points.size())));
        }
        return longest;
    }
}



