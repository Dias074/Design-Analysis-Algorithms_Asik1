
    import java.awt.Point;
import java.util.Arrays;

    public class ClosestPair {
        public static void main(String[] args) {
            Point[] points = {new Point(0, 0), new Point(1, 1), new Point(4, 4), new Point(6, 6)};
            System.out.println("Closest Pair: " + closestPair(points));
        }

        public static double closestPair(Point[] points) {
            Arrays.sort(points, (p1, p2) -> Integer.compare(p1.x, p2.x));
            return closestPairRecursive(points, 0, points.length - 1);
        }

        private static double closestPairRecursive(Point[] points, int left, int right) {
            if (right - left <= 3) {
                return bruteForce(points, left, right);
            }
            int mid = (left + right) / 2;
            double leftDist = closestPairRecursive(points, left, mid);
            double rightDist = closestPairRecursive(points, mid + 1, right);
            double minDist = Math.min(leftDist, rightDist);
            return minDist;
        }

        private static double bruteForce(Point[] points, int left, int right) {
            double minDist = Double.MAX_VALUE;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    minDist = Math.min(minDist, points[i].distance(points[j]));
                }
            }
            return minDist;
        }
    }


