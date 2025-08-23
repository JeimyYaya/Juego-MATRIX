package game;

import threads.Neo;
import threads.Agent;
import java.util.List;

public class MatrixGame {
    private static final int ROWS = 10;
    private static final int COLS = 10;
    private static Board board = new Board(ROWS, COLS);
    private static boolean gameOver = false;
    
    public static void main(String[] args) {
        Neo neo = board.getNeo();
        List<Agent> agents = board.getAgents();

        board.print();

        neo.start();
    
        for (Agent agent : agents) {
            agent.start();
        }
        
        while (!gameOver) {
            try {

                Thread.sleep(500);

                System.out.print("\033[H\033[2J");
                System.out.flush();
                board.print();

                if (neo.hasWon()) {
                    finishGame(neo, agents);
                    System.out.println("¡Neo ganó!");
                }

                for (Agent agent : agents) {
                    if (agent.hasCaughtNeo()) {
                        finishGame(neo, agents);
                        System.out.println("¡Agentes ganaron!");
                    }
                }
                
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    private static void finishGame(Neo neo, List<Agent> agents) {
        gameOver = true;
        neo.interrupt();  
        for (Agent agent : agents) {
            agent.interrupt(); 
        }
    }
}