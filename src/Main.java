import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Drawable[] shapes = null;

        try {
            File inputFile = new File("input.txt");
            Scanner scanner = new Scanner(inputFile);

            if (scanner.hasNextInt()) {
                int size = scanner.nextInt();
                shapes = new Drawable[size];

                for (int i = 0; i < size; i++) {
                    if (scanner.hasNext()) {
                        String type = scanner.next();
                        double value = scanner.nextDouble();

                        if (type.equalsIgnoreCase("circle")) {
                            shapes[i] = new Circle(value);
                        } else if (type.equalsIgnoreCase("cube")) {
                            shapes[i] = new Cube(value);
                        }
                    }
                }
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: input.txt not found.");
            return;
        }

        double totalArea = 0;

        try {
            PrintWriter writer = new PrintWriter("sumAreas.txt");

            if (shapes != null) {
                for (Drawable d : shapes) {
                    if (d != null && d instanceof Shape) {
                        Shape s = (Shape) d;
                        totalArea += s.getArea();
                        writer.println(s.toString());
                    }
                }
            }

            writer.println("--------------------------------------------------");
            writer.println("Total Sum of Areas: " + totalArea);

            writer.close();
            System.out.println("Done. Check sumAreas.txt");

        } catch (FileNotFoundException e) {
            System.out.println("Error writing to file.");
        }
        new ShapeDrawerGUI(shapes);
    }

}