public class BoardDrawer {
    private Board board;

    private static final String NUM_BREAK_HORIZONTAL = " ";
    private static final String NUM_BREAK_VERTICAL = "\n";

    private static final String EMPTY_CHAR = ".";

    private static final int LINE_BREAK_FREQUENCY = 3;
    private static final String LINE_BREAK_HORIZONTAL = "─";
    private static final String LINE_BREAK_VERTICAL = "│";

    public BoardDrawer(Board board) {
        this.board = board;
    }

    public String drawBoard() {
        int charsAddedByBreaks = (Board.SIZE * 3) + (Board.SIZE / LINE_BREAK_FREQUENCY);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Board.SIZE; i ++) {
            // Draw --- horizontal lines
            if (i % LINE_BREAK_FREQUENCY == 0) {
                sb.append(LINE_BREAK_HORIZONTAL.repeat(charsAddedByBreaks + 1));
                sb.append(NUM_BREAK_VERTICAL);
            }

            for (int j = 0; j < Board.SIZE; j ++) {
                // Draw | vertical lines
                if (j % LINE_BREAK_FREQUENCY == 0)
                    sb.append(LINE_BREAK_VERTICAL);

                sb.append(NUM_BREAK_HORIZONTAL);
                sb.append(board.getCell(i, j).hasValue() ? board.getCell(i, j).getValue() : EMPTY_CHAR);
                sb.append(NUM_BREAK_HORIZONTAL);
            }
            sb.append(LINE_BREAK_VERTICAL);
            sb.append(NUM_BREAK_VERTICAL);
        }

        sb.append(LINE_BREAK_HORIZONTAL.repeat(charsAddedByBreaks + 1));

        return sb.toString();
    }
}
