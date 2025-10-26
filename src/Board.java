import java.util.Random;

public class Board {
    private final Cell[][] board;
    private final Random random = new Random();

    private static final int SIZE = 9;

    public Board() {
        board = new Cell[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = new Cell();
            }
        }
    }

    public Cell getCell(int row, int column) {
        return board[row][column];
    }

    public void setCell(int row, int column, int value) {
        board[row][column].setValue(value);
    }

    public Cell[][] getBoard() {
        return board;
    }

    public void generateBoard() {
        for (Cell[] row : board) {
            for (Cell cell : row) {
                cell.setValue(random.nextInt(Cell.MIN_VALUE, Cell.MAX_VALUE + 1));
            }
        }
    }

    public void hideNumbers(int amount) {
        for (int i = 0; i < amount; i++) {
            getCell(random.nextInt(SIZE), random.nextInt(SIZE)).removeValue();
        }
    }
}
