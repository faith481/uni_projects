import java.util.Scanner;

class Stack {
    private int[] Stack;
    private int size;
    private int top;

    // Constructor
    Stack(int size) {
        this.size = size;
        Stack = new int[size];
        top = -1;
    }

    // push operation
    void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full can't push");
        } else {
            System.err.println("");Stack[++top] = value;
            System.out.println(value + "pushed into stack");
        }
    }
    // pop operation
    void pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! cannot pop.");
        } else {
            System.out.println(Stack[top--] + "popped from stack.");
        }
    }
    // peek operation
    void peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty . No top element");
        } else {
            System.out.println("Peek element: " + Stack[top]);
        }
    }
    // top operation
    void top() {
        peek(); //  same functionality
    }
    // isEmpty operation
    boolean isEmpty() {
        return top == -1;
    }
    // isFull operation
    boolean isFull() {
        return top == -1;
    }
}

public class StackMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: \n");
        int size = sc.nextInt();

        Stack s = new Stack(size);

        int choice;
        do {
            System.out.println("\n ------STACK MENU------");
            System.out.println("1. Push");
            System.out.println("2. pop");
            System.out.println("3. peek");
            System.out.println("4. Top");
            System.out.println("5. isEmpty");
            System.out.println("6. isFull");
            System.out.println("7. Exit");
            System.out.println("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = sc.nextInt();
                    s.push(value);
                    break;
                case 2:
                    s.pop();
                    break;
                case 3:
                    s.peek();
                    break;
                case 4:
                    s.top();
                    break;
                case 5:
                    System.out.println(s.isEmpty() ? "Stack is empty": "Stack is not Empty");
                    break;
                case 6:
                    System.out.println(s.isFull() ? "Stack is full": "Stack is NOT FULL");
                    break;
                case 7:
                    System.out.println("Exiting program........");
                    break;
                default:
                    System.out.println("Invalid choice!");
                }
        } while (choice != 7);
        sc.close();
    }
}