public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        board.generateBoard();

        BoardDrawer drawer = new BoardDrawer(board);
        String output = drawer.drawBoard();
        System.out.print(output);
    }
}