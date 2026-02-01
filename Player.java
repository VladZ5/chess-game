public enum Player {
    WHITE("white"), 
    BLACK("black");

    private final String color;
    private boolean isTurn;
    private Piece[] hasCaptured;

    Player(String color) {
        this.color = color;
        this.isTurn = (color.equals("white"));
        this.hasCaptured = new Piece[16];
    }
}