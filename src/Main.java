import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Create stack
        Stack myStack = new Stack(10);

        // Fill directly from the stack
        myStack.fillFromInput();

        // Print stack inverted
        myStack.printInverted();
    }
}