import java.util.Scanner;

class TicTacToe {
    char[][] board;

    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = ' ';
            }
        }
    }

    void dispBoard() {
        System.out.println("+-----+-----+-----+");
        for (int i = 0; i < board.length; i++) {
            System.out.print("|  ");
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + "  |  ");
            }
            System.out.println();
            System.out.println("+-----+-----+-----+");
        }
    }

    void placeMark(int r, int c, char m) {
    board[r][c] = m;
    }

    boolean checkColWin() {
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                return true;
            }
        }
        return false;
    }

    boolean checkRowWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }
        return false;
    }

    boolean checkDiagWin() {
        if ((board[0][0] != ' ' &&
             board[0][0] == board[1][1] &&
             board[1][1] == board[2][2]) ||
            (board[0][2] != ' ' &&
             board[0][2] == board[1][1] &&
             board[1][1] == board[2][0])) {
            return true;
        }
        return false;
    }

    boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }

    boolean isValidMove(int r, int c) {
    if (r >= 0 && r <= 2 && c >= 0 && c <= 2) {
        if (board[r][c] == ' ')
            return true;
        else {
            System.out.println("Cell already occupied!");
            return false;
        }
    } else {
        System.out.println("Invalid Position");
        return false;
    }
}
}

class Player {
    String name;
    char mark;
    TicTacToe t;

    Player(String name, char mark, TicTacToe t) {
        this.name = name;
        this.mark = mark;
        this.t = t;
    }

    void makeMove() {
        Scanner sc = new Scanner(System.in);
        int r, c;
        do {
            System.out.println(name + "'s turn - enter row and col: ");
            r = sc.nextInt();
            c = sc.nextInt();
        } while (!t.isValidMove(r, c));

        t.placeMark(r, c, mark);
    }
}

public class TicTacToeGame {
    public static void main(String[] args) {
        TicTacToe t = new TicTacToe();
        Player p1 = new Player("Lucky", 'X', t);
        Player p2 = new Player("Micky", 'O', t);
        Player cp = p1;

        while (true) {
            t.dispBoard();
            cp.makeMove();

            if (t.checkRowWin() || t.checkColWin() || t.checkDiagWin()) {
                t.dispBoard();
                System.out.println(cp.name + " has won!");
                break;
            } else if (t.isFull()) {
                t.dispBoard();
                System.out.println("Oops!, It's a draw.");
                break;
            }
            cp = (cp == p1) ? p2 : p1;
        }
    }
}