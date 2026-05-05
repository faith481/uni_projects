import java.util.Scanner;

class Stack {
    char Stack[];
    int top;

    Stack(int n) {
        Stack = new char[n];
        top = -1;
    }
    // push operation
    void push(char ch) {
        Stack[++top] = ch;
    }
    //pop operation
    char pop() {
        return Stack[top--];
    }
    boolean isEmpty() {
        return top == -1;
    }
}
    public class ReverseString {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter string: ");
            String str = sc.nextLine();
            Stack s = new Stack(str.length());

            for (int i = 0; i < str.length(); i++)
            s.push(str.charAt(i));

            System.out.println("Revered String: ");
            while (!s.isEmpty())
            System.out.print(s.pop()  + "");
        }
    }
