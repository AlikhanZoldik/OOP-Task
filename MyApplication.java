import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("source.txt");
        Shape shape = new Shape();

        try (Scanner sc = new Scanner(file)) {
            sc.useLocale(Locale.US);

            while (sc.hasNext()) {
                if (!sc.hasNextDouble()) {
                    throw new IllegalArgumentException("Coordinates must be numbers.");
                }
                double x = sc.nextDouble();

                if (!sc.hasNextDouble()) {
                    throw new IllegalArgumentException("Each point must have an x and y coordinate.");
                }
                double y = sc.nextDouble();
                shape.addPoint(new Point(x, y));
            }
        }

        if (shape.getPointCount() < 3) {
            throw new IllegalArgumentException("A shape must have at least three points.");
        }

        System.out.printf(Locale.US, "Perimeter: %.4f%n", shape.calculatePerimeter());
        System.out.printf(Locale.US, "Longest side: %.4f%n", shape.getLongestSide());
        System.out.printf(Locale.US, "Average side: %.4f%n", shape.getAverageSide());
    }
}
