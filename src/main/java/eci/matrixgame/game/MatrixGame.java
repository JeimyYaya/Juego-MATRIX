package game;

import threads.Neo;
import threads.Agent;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MatrixGame {
    private static final int ROWS = 12;
    private static final int COLS = 12;
    private static Board board;
    private static boolean gameOver = false;
    
    public static void main(String[] args) {
        board = new Board(ROWS, COLS);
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
                
                // Verificar victoria/derrota
                if (neo.hasWon()) {
                    System.out.println("¡Neo ganó!");
                    finishGame(neo, agents);
                }

                for (Agent agent : agents) {
                    if (agent.hasCaughtNeo()) {
                        System.out.println("¡Agentes ganaron!");
                        finishGame(neo, agents);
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