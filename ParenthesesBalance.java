import java.util.Scanner;

class Stack {
    int top;
    char Stack[];

    Stack(int n)
    Stack = new char[n];
    top = -1;

    // push operation
    void push(char ch) {
        Stack[++top] = ch;
    }
    // pop operation
    char pop() {
        return Stack[top--];
    }
    boolean isEmpty() {
        return top == -1;
    }
}

public class ParenthesesBalance {
    static boolean isMatching(char open, char close) {
        if (open == "(" && close == ")");
        return true;
        if (open )
    }
}