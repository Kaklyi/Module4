import java.util.Scanner;

public class ShapeArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Sphere
        System.out.print("Please enter the radius of the sphere: ");
        double sphereRadius = input.nextDouble();

        Sphere sphere = new Sphere(sphereRadius);

        // Cylinder
        System.out.print("\nPlease enter the radius of the cylinder: ");
        double cylinderRadius = input.nextDouble();

        System.out.print("Please enter the height of the cylinder: ");
        double cylinderHeight = input.nextDouble();

        Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);

        // Cone
        System.out.print("\nPlease enter the radius of the cone: ");
        double coneRadius = input.nextDouble();

        System.out.print("Please enter the height of the cone: ");
        double coneHeight = input.nextDouble();

        Cone cone = new Cone(coneRadius, coneHeight);

        // Store in array
        Shape[] shapeArray = { sphere, cylinder, cone };

        System.out.println("\n====== Shape Summary =======\n");

        for (Shape shape : shapeArray) {
            System.out.println(shape);
        }

        input.close();
    }
}