import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class Board {
    private final Cell[][] board;
    private final Random random = new Random();

    public static final int SIZE = 9;
    public static final int BLOCK_SIZE = 3;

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

    public boolean generateBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Cell cell = getCell(i, j);

                if (cell.hasValue())
                    continue;

                int[] possibleValues = IntStream.range(Cell.MIN_VALUE, Cell.MAX_VALUE + 1).toArray();
                shuffleArray(possibleValues);

                for (int value : possibleValues) {
                    if (!isValueCorrect(i, j, value))
                        continue;

                    cell.setValue(value);

                    if (generateBoard()) {
                        return true;
                    }

                    cell.removeValue();
                }
                return false;
            }
        }
        return true;
    }

    public void hideNumbers(int amount) {
        for (int i = 0; i < amount; i++) {
            getCell(random.nextInt(SIZE), random.nextInt(SIZE)).removeValue();
        }
    }

    private Cell[] getCellsInRow(int row) {
        return board[row];
    }

    private Cell[] getCellsInColumn(int column) {
        Cell[] cellsInColumn = new Cell[SIZE];
        for (int i = 0; i < SIZE; i++) {
            cellsInColumn[i] = getCell(i, column);
        }
        return cellsInColumn;
    }

    private Cell[] getCellsInBlock(int row, int column) {
        int blockStartRow = (row / BLOCK_SIZE) * BLOCK_SIZE;
        int blockStartColumn = (column / BLOCK_SIZE) * BLOCK_SIZE;

        Cell[] cellsInBlock = new Cell[BLOCK_SIZE * BLOCK_SIZE];

        int index = 0;
        for (int i = blockStartRow; i < blockStartRow + BLOCK_SIZE; i++) {
            for (int j = blockStartColumn; j < blockStartColumn + BLOCK_SIZE; j++) {
                cellsInBlock[index] =  getCell(i, j);
                index++;
            }
        }

        return  cellsInBlock;
    }

    private boolean isValueCorrect(int row, int column, int valueToPlace) {
        boolean appearsInRow = Arrays.stream(getCellsInRow(row)).anyMatch(cell -> cell.getValue() == valueToPlace);
        boolean appearsInColumn = Arrays.stream(getCellsInColumn(column)).anyMatch(cell -> cell.getValue() == valueToPlace);
        boolean appearsInBlock = Arrays.stream(getCellsInBlock(row, column)).anyMatch(cell -> cell.getValue() == valueToPlace);

        return !(appearsInRow || appearsInColumn || appearsInBlock);
    }

    public void shuffleArray(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
}
