package chess;

public class Horse extends ChessPiece {
    public Horse(String color) {
        super(color);
    }

    @Override
    public String getColor() {
        return this.color;
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        if (toLine < 0 || toLine > 8 || toColumn < 0 || toColumn > 8) {
            return false;
        }
        if (line == toLine && column == toColumn) {
            return false;
        }

        int deltaLine = Math.abs(toLine - line);
        int deltaColumn = Math.abs(toColumn - column);

        boolean correctMove = (deltaLine == 2 && deltaColumn == 1) || (deltaLine == 1 && deltaColumn == 2);
        if (!correctMove) return false;

        ChessPiece destinationPiece = chessBoard.board[toLine][toColumn];
        if (destinationPiece != null && destinationPiece.getColor().equals(this.color)) {
            return false;
        }
        return true;
    }

    @Override
    public String getSymbol() {
        return "H";
    }
}
