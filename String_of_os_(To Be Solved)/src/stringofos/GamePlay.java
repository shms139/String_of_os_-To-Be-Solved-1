package stringofos;

import java.util.Scanner;

public class GamePlay {

    private State board = new State(3);

    public void playGame() {
        System.out.println(board);

        while (true) {

            System.out.println("************ USER ************");
            getUserMove();
            System.out.println(board);

            if (board.lose()) {
                System.out.println("Computer Wins!");
                break;
            }

            System.out.println("************ COMPUTER ************");
            getComputerMove();
            System.out.println(board);

            if (board.lose()) {
                System.out.println("User Wins!");
                break;
            }
        }
    }

    private void getUserMove() {
        Scanner s = new Scanner(System.in);
        int row, col;

        while (true) {
            System.out.print("Enter row (1-3): ");
            row = s.nextInt();
            System.out.print("Enter column (1-3): ");
            col = s.nextInt();

            if (row >= 1 && row <= 3 && col >= 1 && col <= 3) {
                break;
            }
            System.out.println("Invalid input, try again.");
        }

        board.play(row - 1, col - 1);
    }

    private void getComputerMove() {
        Board_Eval bestMove = alphaBetaMax(board, Integer.MIN_VALUE, Integer.MAX_VALUE);
        board = bestMove.getBoard();
    }
    

    private Board_Eval alphaBetaMax(State b, int alpha, int beta) {
        if (b.lose()) {
            return new Board_Eval(b, b.eval());
        }
    
        int maxEval = Integer.MIN_VALUE;
        State bestBoard = null;
    
        for (State next : b.get_Next_States()) {
            Board_Eval be = alphaBetaMin(next, alpha, beta);
            if (be.getEval() > maxEval) {
                maxEval = be.getEval();
                bestBoard = next;
            }
    
            alpha = Math.max(alpha, maxEval);
            if (beta <= alpha) {
                break;
            }
        }
    
        return new Board_Eval(bestBoard, maxEval);
    }
    
    private Board_Eval alphaBetaMin(State b, int alpha, int beta) {
        if (b.lose()) {
            return new Board_Eval(b, b.eval());
        }
    
        int minEval = Integer.MAX_VALUE;
        State bestBoard = null;
    
        for (State next : b.get_Next_States()) {
            Board_Eval be = alphaBetaMax(next, alpha, beta);
            if (be.getEval() < minEval) {
                minEval = be.getEval();
                bestBoard = next;
            }
    
            beta = Math.min(beta, minEval);
            if (beta <= alpha) {
                break; 
            }
        }
    
        return new Board_Eval(bestBoard, minEval);
    }
    
    public static void main(String[] args) {
        new GamePlay().playGame();
    }
}

class Board_Eval {
    private State board;
    private int eval;

    public Board_Eval(State board, int eval) {
        this.board = board;
        this.eval = eval;
    }

    public State getBoard() {
        return board;
    }

    public int getEval() {
        return eval;
    }
}
