public class Board {
    char[] files;
    int[] ranks;
    Position[][] positions;
    public Board() {
        ranks = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        files = new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};
        positions = new Position[8][8];

        initBoard();
    }

    private void initBoard() {
        for (int rank : ranks) {
            for (char file : files) {
                int row = 8 - rank;
                int col = file - 'a';
                String pos = "" + file + rank;
                positions[row][col] = Position.valueOf(pos.toUpperCase());

                if (rank <= 2 || rank >= 7) {
                    System.out.print('p');
                } else {
                    System.out.print('.');
                }

                if (col == 7) System.out.print('\n');
            }
        }
    }
}