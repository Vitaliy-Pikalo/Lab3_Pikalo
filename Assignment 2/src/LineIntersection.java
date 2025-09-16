// LineIntersection.java
public class LineIntersection {
    double m, b; // slope and intercept
    public LineIntersection(double m, double b) { this.m = m; this.b = b; }

    // find intersection
    public static void intersect(LineIntersection a, LineIntersection c) {
        if (a.m == c.m) {
            System.out.println("No intersection (parallel).");
            return;
        }
        double x = (c.b - a.b) / (a.m - c.m);
        double y = a.m * x + a.b;
        System.out.println("Intersection: (" + x + ", " + y + ")");
    }
}
