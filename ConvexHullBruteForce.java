import java.util.ArrayList;
import java.util.List;

public class ConvexHullBruteForce {

    // Helper function to calculate cross product of vectors OA and OB
    // Cross product is positive if OAB makes a counter-clockwise turn
    private static int crossProduct(Point O, Point A, Point B) {
        return (A.x - O.x) * (B.y - O.y) - (A.y - O.y) * (B.x - O.x);
    }

    // Function to determine if point B is to the left of line OA
    private static boolean isCounterClockwise(Point O, Point A, Point B) {
        return crossProduct(O, A, B) > 0;
    }

    // Function to find convex hull using brute force
    public static List<Point> findConvexHull(Point[] points) {
        List<Point> hull = new ArrayList<>();

        if (points.length < 3) {
            return hull; // Not enough points to form a convex hull
        }

        int n = points.length;

        // Iterate through all possible combinations of three points
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    boolean valid = true;
                    Point p = points[i];
                    Point q = points[j];
                    Point r = points[k];

                    // Check if points i, j, k form a counter-clockwise turn
                    for (int m = 0; m < n; m++) {
                        if (m == i || m == j || m == k) {
                            continue; // Skip points p, q, r
                        }
                        if (isCounterClockwise(p, q, points[m])) {
                            valid = false;
                            break;
                        }
                    }

                    // If valid, add points p, q, r to the hull
                    if (valid) {
                        hull.add(p);
                        hull.add(q);
                        hull.add(r);
                    }
                }
            }
        }

        return hull;
    }

    // Sample Point class with x and y coordinates
    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        Point[] points = {
            new Point(0, 3),
            new Point(2, 2),
            new Point(1, 1),
            new Point(2, 1),
            new Point(3, 0),
            new Point(0, 0),
            new Point(3, 3)
        };

        List<Point> convexHull = findConvexHull(points);
        System.out.println("Convex Hull Points:");
        for (Point point : convexHull) {
            System.out.println("(" + point.x + ", " + point.y + ")");
        }
    }
}

