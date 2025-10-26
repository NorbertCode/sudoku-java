public class Main {
    public static void main(String[] args) {
        BoardTermLoop loop = new BoardTermLoop(new Board());
        loop.setup();
        loop.loop();
    }
}