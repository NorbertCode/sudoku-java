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

    public void setBoard(Cell[][] newBoard) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = newBoard[i][j];
            }
        }
    }

    public void solve() {
        solver(true, 0);
    }

    public int countSolutions() {
        return solver(false, 0);
    }

    public void hideNumbers(int amount) {
        for (int i = 0; i < amount; i++) {
            Cell randomCell = getCell(random.nextInt(SIZE), random.nextInt(SIZE));
            int previousValue = randomCell.getValue();

            randomCell.removeValue();
            randomCell.setModifiable(true);

            if (countSolutions() != 1) {
                randomCell.setValue(previousValue); // Revert the change if it causes multiple solutions
                randomCell.setModifiable(false);
                i--;
            }
        }
    }

    public boolean isSolved() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (!getCell(i, j).hasValue() || !isCellCorrect(i, j)) {
                    return false;
                }
            }
        }
        return true;
    }

    // Both solves and counts solutions depending on the arguments, quite ugly but avoids code duplication
    private int solver(boolean applyFirstSolution, int previousSolutions) {
        if (previousSolutions > 1) {
            return previousSolutions; // You only need to know if there's more than one solution
        }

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

                    previousSolutions = solver(applyFirstSolution, previousSolutions);
                    if (applyFirstSolution && previousSolutions > 0) {
                        return previousSolutions; // A solution was found
                    }

                    cell.removeValue();
                }
                return previousSolutions; // No solution found here
            }
        }
        return previousSolutions + 1; // A solution was found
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

    private boolean isCellCorrect(int row, int column) {
        Cell checkedCell = getCell(row, column);

        if (!checkedCell.hasValue()) {
            return false;
        }

        boolean appearsInRow = Arrays.stream(getCellsInRow(row)).filter(cell -> cell.getValue() == checkedCell.getValue()).count() > 1;
        boolean appearsInColumn = Arrays.stream(getCellsInColumn(column)).filter(cell -> cell.getValue() == checkedCell.getValue()).count() > 1;
        boolean appearsInBlock = Arrays.stream(getCellsInBlock(row, column)).filter(cell -> cell.getValue() == checkedCell.getValue()).count() > 1;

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
