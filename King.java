package chess;

public class King extends ChessPiece {
    public King(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return this.color;
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        if (toLine < 0 || toLine > 7 || toColumn < 0 || toColumn > 7) {
            return false;
        }
        if (line == toLine && column == toColumn) {
            return false;
        }

        int dLine = Math.abs(toLine - line);
        int dCol = Math.abs(toColumn - column);

        if (dLine <= 1 && dCol <= 1) {
            ChessPiece target = chessBoard.board[toLine][toColumn];
            if (target == null) return true;
            return !target.getColor().equals(this.color);
        }

        return false;
    }

    @Override
    public String getSymbol() {
        return "K";
    }

    public boolean isUnderAttack(ChessBoard board, int line, int column) {
        if (line < 0 || line >= 8 || column < 0 || column >= 8) {
            return false;
        }

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                ChessPiece figure = board.board[i][j];

                if (figure != null && !figure.getColor().equals(this.color)) {
                    if (figure.canMoveToPosition(board, line, column, i, j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
