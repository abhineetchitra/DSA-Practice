import java.util.Scanner;

public class HouseTransform {

    // Method to print points
    public static void printPoints(double[][] points) {
        System.out.println("Transformed Points:");
        for (int i = 0; i < points.length; i++) {
            System.out.printf("(%.2f, %.2f)%n", points[i][0], points[i][1]);
        }
    }

    // Translation
    public static double[][] translate(double[][] points, double tx, double ty) {
        double[][] result = new double[points.length][2];
        for (int i = 0; i < points.length; i++) {
            result[i][0] = points[i][0] + tx;
            result[i][1] = points[i][1] + ty;
        }
        return result;
    }

    // Scaling
    public static double[][] scale(double[][] points, double sx, double sy) {
        double[][] result = new double[points.length][2];
        for (int i = 0; i < points.length; i++) {
            result[i][0] = points[i][0] * sx;
            result[i][1] = points[i][1] * sy;
        }
        return result;
    }

    // Rotation
    public static double[][] rotate(double[][] points, double angleDegrees) {
        double[][] result = new double[points.length][2];
        double radians = Math.toRadians(angleDegrees);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);

        for (int i = 0; i < points.length; i++) {
            result[i][0] = points[i][0] * cos - points[i][1] * sin;
            result[i][1] = points[i][0] * sin + points[i][1] * cos;
        }
        return result;
    }

    // Reflection about X or Y axis
    public static double[][] reflect(double[][] points, String axis) {
        double[][] result = new double[points.length][2];
        for (int i = 0; i < points.length; i++) {
            if (axis.equalsIgnoreCase("x")) {
                result[i][0] = points[i][0];
                result[i][1] = -points[i][1];
            } else if (axis.equalsIgnoreCase("y")) {
                result[i][0] = -points[i][0];
                result[i][1] = points[i][1];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of points
        System.out.print("Enter number of points: ");
        int n = sc.nextInt();
        double[][] points = new double[n][2];

        // Input points
        for (int i = 0; i < n; i++) {
            System.out.print("Enter x and y for point " + (i + 1) + ": ");
            points[i][0] = sc.nextDouble();
            points[i][1] = sc.nextDouble();
        }

        System.out.println("\nChoose Transformation:");
        System.out.println("1. Translation");
        System.out.println("2. Scaling");
        System.out.println("3. Rotation");
        System.out.println("4. Reflection");
        System.out.print("Your choice: ");
        int choice = sc.nextInt();

        double[][] transformed = new double[n][2];

        switch (choice) {
            case 1:
                System.out.print("Enter translation tx and ty: ");
                double tx = sc.nextDouble();
                double ty = sc.nextDouble();
                transformed = translate(points, tx, ty);
                break;

            case 2:
                System.out.print("Enter scaling factors sx and sy: ");
                double sx = sc.nextDouble();
                double sy = sc.nextDouble();
                transformed = scale(points, sx, sy);
                break;

            case 3:
                System.out.print("Enter angle of rotation (degrees): ");
                double angle = sc.nextDouble();
                transformed = rotate(points, angle);
                break;

            case 4:
                System.out.print("Enter axis to reflect (x or y): ");
                String axis = sc.next();
                transformed = reflect(points, axis);
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        printPoints(transformed);
        sc.close();
    }
}
