import java.util.Scanner;

public class ComputeFatorial {
    public static long factorial(int n) {
        if (n == 0)
        return 1;
        else
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non- negative integer: ");

        int n = input.nextInt();

        System.out.println("The factorial of " + n  + " is:   \n"  + factorial(n));
    }
}
