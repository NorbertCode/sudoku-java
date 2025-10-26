import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BoardTermLoop {
    private final Board board;
    private final BoardDrawer drawer;

    private final Scanner scanner = new Scanner(System.in);

    public BoardTermLoop(Board board) {
        this.board = board;
        board.solve();

        drawer = new BoardDrawer(board);
    }

    public void setup() {
        int hiddenNumbers = getUserNumericInput("Enter number of hidden numbers: ");
        board.hideNumbers(hiddenNumbers);
    }

    public void loop() {
        do {
            System.out.print(drawer.drawBoard());
            System.out.println();

            int row = getUserNumericInput("Enter row number: ");
            int column = getUserNumericInput("Enter column number: ");
            int value = getUserNumericInput("Enter value to set: ");

            Cell cell = board.getCell(row - 1, column - 1);
            if (cell.isModifiable()) {
                cell.setValue(value);
            }
            else {
                System.out.println("This cell is not modifiable. Please choose another cell.");
            }

            System.out.println(board.isSolved());

        } while (!board.isSolved());

        System.out.print(drawer.drawBoard());
        System.out.println("\nCongratulations! You have completed the board.");
    }

    private int getUserNumericInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = scanner.nextInt();
                return input;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                scanner.next(); // Clear the invalid input
            }
        }
    }
}
