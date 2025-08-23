package threads;
 
import game.Board;
import java.util.List;
import java.util.Random;

public class Neo extends Thread {
    private int row;
    private int col;
    private Board board;
    private Board.Position phone;
    private List<Agent> agents;
    private boolean activeExecution = true;
    
    public Neo(int row, int col, Board board, 
               Board.Position phone, List<Agent> agents) {
        this.row = row;
        this.col = col;
        this.board = board;
        this.phone = phone;
        this.agents = agents;
    }
    
    @Override
    public void run() {
        Random rand = new Random();

        while (activeExecution && !hasWon()) {
            move();

            try {
                Thread.sleep(800 + rand.nextInt(400)); 
            } catch (InterruptedException e) {
                System.out.println("Hilo de Neo interrumpido");
                activeExecution = false;
            }
        }
    }

    public void move() {
        int df = Integer.compare(phone.row, row);
        int dc = Integer.compare(phone.col, col);

        int newRow = row + df;
        int newCol = col + dc;

        if (!board.validMovement(newRow, newCol) || 
            board.agentPosition(newRow, newCol)) {
    
            int[][] directions = {{df, dc}, {df, 0}, {0, dc}, {-df, dc}, {df, -dc}};
            boolean moved = false;

            for (int[] dir : directions) {
                newRow = row + dir[0];
                newCol = col + dir[1];

                if (board.validMovement(newRow, newCol) && 
                    !board.agentPosition(newRow, newCol)) {
                    moved = true;
                    break;
                }
            }

            if (!moved) return;
        }
        
        board.updatePosition(row, col, newRow, newCol, 'N');
        row = newRow;
        col = newCol;

        board.print();
    }

    public boolean hasWon() {
        return row == phone.row && col == phone.col;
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