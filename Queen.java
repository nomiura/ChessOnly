package chess;

public class Queen extends ChessPiece {
    public Queen(String color) {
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

        if (dLine == dCol) {
            int stepLine = (toLine - line > 0) ? 1 : -1;
            int stepColumn = (toColumn - column > 0) ? 1 : -1;
            int r = line + stepLine;
            int c = column + stepColumn;
            while (r != toLine && c != toColumn) {
                if (chessBoard.board[r][c] != null) return false;
                r += stepLine;
                c += stepColumn;
            }
        } else if (line == toLine || column == toColumn) {
            if (line == toLine) {
                int step = (toColumn - column > 0) ? 1 : -1;
                for (int c = column + step; c != toColumn; c += step) {
                    if (chessBoard.board[line][c] != null) return false;
                }
            } else {
                int step = (toLine - line > 0) ? 1 : -1;
                for (int r = line + step; r != toLine; r += step) {
                    if (chessBoard.board[r][column] != null) return false;
                }
            }
        } else {
            return false;
        }

        ChessPiece dest = chessBoard.board[toLine][toColumn];
        if (dest != null && dest.getColor().equals(this.color)) return false;

        return true;
    }

    @Override
    public String getSymbol() {
        return "Q";
    }
}
