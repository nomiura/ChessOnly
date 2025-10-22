package chess;

public class Rook extends ChessPiece {

    public Rook(String color) {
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

        if (line != toLine && column != toColumn) return false;

        if (line == toLine) {
            int step = (toColumn - column > 0) ? 1 : -1;
            for (int i = column + step; i != toColumn; i += step) {
                if (chessBoard.board[line][i] != null) return false;
            }
        } else {
            int step = (toLine - line > 0) ? 1 : -1;
            for (int j = line + step; j != toLine; j += step) {
                if (chessBoard.board[j][column] != null) return false;
            }
        }

        ChessPiece destination = chessBoard.board[toLine][toColumn];
        if (destination != null && destination.getColor().equals(this.color)) return false;
        return true;
    }

    @Override
    public String getSymbol() {
        return "R";
    }
}
