// LineIntersectionRunner.java
import java.util.Scanner;

public class LineIntersectionRunner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter m1 and b1: ");
        LineIntersection l1 = new LineIntersection(sc.nextDouble(), sc.nextDouble());

        System.out.print("Enter m2 and b2: ");
        LineIntersection l2 = new LineIntersection(sc.nextDouble(), sc.nextDouble());

        LineIntersection.intersect(l1, l2);
    }
}
