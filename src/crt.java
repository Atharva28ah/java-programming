import java.util.Scanner;

class StackDemo {
    int stack[];
    int index1 = -1;
    final int MAX_SIZE = 100;  // Define max size of the stack

    // Constructor to initialize the stack
    public StackDemo() {
        stack = new int[MAX_SIZE];
    }

    // Method to push an element onto the stack
    void push(int value) {
        if (index1 == MAX_SIZE - 1) {
            System.out.println("Stack Overflow! Cannot add more elements.");
        } else {
            stack[++index1] = value;
            System.out.println(value + " added to the stack.");
        }
    }

    // Method to pop an element from the stack
    void pop() {
        if (index1 == -1) {
            System.out.println("Stack Underflow! No elements to delete.");
        } else {
            System.out.println("Deleted element: " + stack[index1--]);
        }
    }

    // Method to display stack elements
    void display() {
        if (index1 == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= index1; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        StackDemo stack = new StackDemo();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add elements");
            System.out.println("2. Delete elements");
            System.out.println("3. Display Elements");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt(); // Take user input for choice

            switch (choice) {
                case 1:
                    System.out.print("Enter element to add: ");
                    int value = scanner.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    System.out.println("Exiting the program...");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 4.");
            }
        } while (choice != 4);

        scanner.close(); // Close the scanner to prevent resource leaks
}
}
