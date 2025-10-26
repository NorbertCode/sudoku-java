public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        board.generateBoard();
        board.hideNumbers(60);

        BoardDrawer drawer = new BoardDrawer(board);
        String output = drawer.drawBoard();
        System.out.print(output);
    }
}