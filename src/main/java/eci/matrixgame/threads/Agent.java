package threads;

import game.Board;
import java.util.Random;

public class Agent extends Thread{
    private int row;
    private int col;
    private Board board;
    private Neo neo;
    private boolean activeExecution = true;

    public Agent(int row, int col, Board board) {
        this.row = row;
        this.col = col;
        this.board = board;
        this.neo = board.getNeo();
    }
    
    @Override
    public void run() {
        Random rand = new Random();

        while (activeExecution && !hasCaughtNeo()) {
            move();

            try {
                Thread.sleep(600 + rand.nextInt(400)); 
            } catch (InterruptedException e) {
                //System.out.println("Hilo de Agente interrumpido");
                activeExecution = false;
            }
        }
    }

    public void move() {
        int df = Integer.compare(neo.getRow(), row);
        int dc = Integer.compare(neo.getCol(), col);

        int newRow = row + df;
        int newCol = col + dc;

        if (!board.validMovement(newRow, newCol)) {
            int[][] directions = {{df, dc}, {df, 0}, {0, dc}, {-df, dc}, {df, -dc},
                                 {1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            boolean moved = false;

            for (int[] dir : directions) {
                newRow = row + dir[0];
                newCol = col + dir[1];

                if (board.validMovement(newRow, newCol)) {
                    moved = true;
                    break;
                }
            }

            if (!moved) return; 
        }
        
        board.updatePosition(row, col, newRow, newCol, 'A');
        row = newRow;
        col = newCol;

        //board.print();
    }

    public boolean hasCaughtNeo() {
        return row == neo.getRow() && col == neo.getCol();
    }

    public void stopExecution() {
        activeExecution = false;
        this.interrupt();
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}