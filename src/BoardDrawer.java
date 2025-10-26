public class BoardDrawer {
    private Board board;

    private static final String HORIZONTAL_BREAK = " ";
    private static final String VERTICAL_BREAK = "\n";

    private static final String EMPTY_CHAR = ".";

    public BoardDrawer(Board board) {
        this.board = board;
    }

    public String drawBoard() {
        StringBuilder sb = new StringBuilder();
        for (Cell[] row : board.getBoard()) {
            for (Cell cell : row) {
                sb.append(HORIZONTAL_BREAK);
                sb.append(cell.hasValue() ? cell.getValue() : EMPTY_CHAR);
                sb.append(HORIZONTAL_BREAK);
            }
            sb.append(VERTICAL_BREAK);
        }
        return sb.toString();
    }
}
