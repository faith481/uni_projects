import java.util.Scanner;

public class QuadrRev {
    //Method to calculate and print quadratic roots
    public static void QuadRoots(double a, double b, double c) {
         double discriminant = (Math.pow(b, 2)) - (4 * a * c);
         
         if (discriminant < 0) {
            System.out.println("Roots are complex i.e no real roots");
            }else {
                double r1 = (-b + Math.sqrt(discriminant) / 2 * a);
                double r2 = (-b - Math.sqrt(discriminant) / 2 * a);

// print as double with 6 decimal places
                System.out.printf("Root1 = %.6f\n", r1);
                System.out.printf("Root2 = %.6f\n", r2);
            }
         }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //PROMPT USER DETAILS
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        System.out.println("Enter your matric no: ");
        String matricno = input.nextLine();
        System.out.println("Enter your course code: ");
        String CourseCode = input.nextLine();

        // display user details
        System.out.println("\n------STUDENT DETAILS----------\n");
        System.out.println("Name: " + name);
        System.out.println("Matriculation number: " + matricno);
        System.out.println("Coursecode: " + CourseCode);
        
        

        //enter values for a, b, and c
        System.out.println("Enter value for A: ");
        double A = input.nextDouble();
        System.out.println("Enter value for B: ");
        double B = input.nextDouble();
        System.out.println("Enter value for C: ");
        double C = input.nextDouble();

        QuadRoots(A, B, C);

        //Interchange
        for (int i = 1; i <= 5; i++) {
            double temp = A;
            A = B;
            B = C;
            C = temp;
            System.out.printf("Interchange %d: A = %.6f B = %.6f C = %.6f\n", i, A, B, C);

            QuadRoots(A, B, C);
        }
        input.close();
        }
    }
