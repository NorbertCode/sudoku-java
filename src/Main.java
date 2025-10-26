public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        board.solve();
        board.hideNumbers(30);

        System.out.println(board.countSolutions());

        BoardDrawer drawer = new BoardDrawer(board);
        String output = drawer.drawBoard();
        System.out.print(output);
    }
}