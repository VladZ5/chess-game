public abstract class Piece {
    private static Position startPosition;
    public Position currentPosition;

    public Piece(Position position) {
        this.startPosition = position;
        this.currentPosition = startPosition;
    }

    public Position move(Position before);
}