package stringofos;

import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Dallal, Z
 */
public class State {

    private int width = 3;

    private char[][] board;

    private int last_move_r = -1;
    private int last_move_c = -1;

    public State(int width) {
        this.width = width;
        board = new char[width][width];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                board[i][j] = ' ';
            }
        }
    }

    public State(State state) {
        this.width = state.width;
        board = new char[width][width];
        for (int i = 0; i < width; i++) {
            System.arraycopy(state.board[i], 0, board[i], 0, width);
        }

    }

    public int getWidth() {
        return this.width;
    }

    public void play(int x, int y) {
        if (board[x][y] == ' ') {
            board[x][y] = 'O';
        }
        this.last_move_r = x;
        this.last_move_c = y;
    }

    public List<State> get_Next_States() {
        List<State> nextBoards = new LinkedList<>();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                if (board[i][j] == ' ') {
                    State nextBoard = new State(this);
                    nextBoard.play(i, j);
                    nextBoards.add(nextBoard);
                }
            }
        }
        return nextBoards;
    }
    public int eval() {
    int eval = 0;

    if (this.lose()) {
        return -1000; // 
    }
    return 0; //  
    }
    
    
    public boolean lose() {
        int row = this.last_move_r;
        int col = this.last_move_c;
        //check row
        List<Character> collected_row = new LinkedList<>();
        for (int c = 0; c < width; c++) {
            collected_row.add(board[row][c]);
        }
        if (all_are_O(collected_row)) {
            return true;
        }
        //check row
        List<Character> collected_col = new LinkedList<>();
        for (int r = 0; r < width; r++) {
            collected_col.add(board[r][col]);
        }
        if (all_are_O(collected_col)) {
            return true;
        }

        if (row == col) {
            List<Character> collected_d1 = new LinkedList<>();
            for (int i = 0; i < width; i++) {
                collected_d1.add(board[i][i]);
            }
            if (all_are_O(collected_d1)) {
                return true;
            }
        }

        if (row == (width - (col + 1))) {
            List<Character> collected_d1 = new LinkedList<>();
            for (int i = 0; i < width; i++) {
                collected_d1.add(board[i][width - (i + 1)]);
            }
            if (all_are_O(collected_d1)) {
                return true;
            }
        }
        return false;
    }

    private boolean all_are_O(List<Character> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != 'O') {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("   ");
        for (int i = 0; i < width; i++) {
            sb.append(i+1);
            sb.append(" | ");
        }
        sb.delete(sb.length() - 2, sb.length() - 1);
        sb.append("\n");
        sb.append("   ");
        for (int i = 0; i < width; i++) {
            sb.append("....");
        }
        sb.delete(sb.length() - 2, sb.length() - 1);
        sb.append("\n");
        for (int i = 0; i < width; i++) {
            sb.append(i+1);
            sb.append(": ");
            for (int j = 0; j < width; j++) {
                sb.append(board[i][j]);
                sb.append(" | ");
            }
            sb.delete(sb.length() - 2, sb.length() - 1);
            sb.append('\n');
        }
        return sb.toString();
    }

}
