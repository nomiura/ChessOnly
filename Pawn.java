package chess;

public class Pawn extends ChessPiece {

    public Pawn(String color) {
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
        ChessPiece target = chessBoard.board[toLine][toColumn];

        int direction = color.equals("White") ? 1 : -1;
        int startRow = color.equals("White") ? 1 : 6;

        if (column == toColumn && target == null) {
            if (toLine - line == direction) return true;
            if (line == startRow && toLine - line == 2 * direction &&
                    chessBoard.board[line + direction][column] == null) return true;
        }

        if (Math.abs(toColumn - column) == 1 && toLine - line == direction && target != null) {
            return !target.getColor().equals(this.color);
        }
        return false;
    }

    @Override
    public String getSymbol() {
        return "P";
    }
}
