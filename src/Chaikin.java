import java.util.ArrayList;
import java.util.List;

public class Chaikin {

    public static List<Point2D> chaikinIteration(List<Point2D[]> lines) {
        List<Point2D> result = new ArrayList<>();

        // Keep first point
        result.add(lines.get(0)[0]);

        for (Point2D[] line : lines) {
            Point2D p1 = line[0];
            Point2D p2 = line[1];

            Point2D q = new Point2D(
                    0.75 * p1.x + 0.25 * p2.x,
                    0.75 * p1.y + 0.25 * p2.y);

            Point2D r = new Point2D(
                    0.25 * p1.x + 0.75 * p2.x,
                    0.25 * p1.y + 0.75 * p2.y);

            result.add(q);
            result.add(r);
        }

        // Keep last point
        Point2D[] lastLine = lines.get(lines.size() - 1);
        result.add(lastLine[1]);

        return result;
    }

    public static List<Point2D[]> connectPoints(List<Point2D> pts) {
        List<Point2D[]> lines = new ArrayList<>();

        for (int i = 0; i < pts.size() - 1; i++) {
            lines.add(new Point2D[] { pts.get(i), pts.get(i + 1) });
        }

        return lines;
    }
}