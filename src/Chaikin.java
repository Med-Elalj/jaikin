import java.util.ArrayList;
import java.util.List;

public class Chaikin {
    
    /**
     * Applies the Chaikin curve smoothing algorithm to a list of points.
     * 
     * @param points The input points
     * @return A new list of smoothed points
     */
    public static List<Point2D> smooth(List<Point2D> points) {
        if (points == null || points.size() <= 2) {
            return points;
        }
        
        List<Point2D> newPoints = new ArrayList<>();
        
        // Keep the start point
        newPoints.add(points.get(0));
        
        // Process each segment between consecutive points
        for (int i = 0; i < points.size() - 1; i++) {
            Point2D p1 = points.get(i);
            Point2D p2 = points.get(i + 1);
            
            // Calculate Q point (75% along from p1 to p2)
            float qx = 0.75f * p1.getX() + 0.25f * p2.getX();
            float qy = 0.75f * p1.getY() + 0.25f * p2.getY();
            
            // Calculate R point (25% along from p1 to p2)
            float rx = 0.25f * p1.getX() + 0.75f * p2.getX();
            float ry = 0.25f * p1.getY() + 0.75f * p2.getY();
            
            newPoints.add(new Point2D(qx, qy));
            newPoints.add(new Point2D(rx, ry));
        }
        
        // Keep the end point
        newPoints.add(points.get(points.size() - 1));
        
        return newPoints;
    }
}
