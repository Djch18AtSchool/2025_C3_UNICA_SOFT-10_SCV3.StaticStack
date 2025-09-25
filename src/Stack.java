import java.util.Scanner;

public class Stack {

    // Attributes
    private final char[] elements;
    private int top;

    public Stack(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Stack size must be greater than 0.");
        }
        this.elements = new char[size];
        this.top = -1;
    }

    // Getters
    public int getSize() {
        return elements.length;
    }

    public int getCount() {
        return top + 1;
    }

    // Methods
    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == elements.length - 1;
    }

    public void push(char character) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full.");
        }
        elements[++top] = character;
    }

    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return elements[top--];
    }

    public char peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return elements[top];
    }

    public void fillFromInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter up to " + getSize() + " characters to fill the stack:");

        while (!isFull()) {
            System.out.print("Character " + (getCount() + 1) + ": ");
            char c = scanner.next().charAt(0);
            push(c);
        }
    }

    public void printInverted() {
        Stack temp = new Stack(getSize());

        // Copy into temp in reverse order
        for (int i = top; i >= 0; i--) {
            temp.push(elements[i]);
        }

        System.out.print("Inverted Stack: ");
        while (!temp.isEmpty()) {
            System.out.print(temp.pop() + " ");
        }
        System.out.println();
    }
}
