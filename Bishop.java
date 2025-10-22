package chess;

public class Bishop extends ChessPiece {

    public Bishop(String color) {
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

        int deltaLine = Math.abs(toLine - line);
        int deltaColumn = Math.abs(toColumn - column);

        if (deltaLine != deltaColumn) return false;

        int stepLine = (toLine - line > 0) ? 1 : -1;
        int stepColumn = (toColumn - column > 0) ? 1 : -1;

        int currentLine = line + stepLine;
        int currentColumn = column + stepColumn;

        while (currentLine != toLine && currentColumn != toColumn) {
            if (chessBoard.board[currentLine][currentColumn] != null) {
                return false;
            }
            currentLine += stepLine;
            currentColumn += stepColumn;
        }
        ChessPiece destination = chessBoard.board[toLine][toColumn];
        if (destination != null && destination.getColor().equals(this.color)) {
            return false;
        }
        return true;
    }

    @Override
    public String getSymbol() {
        return "B";
    }
}
