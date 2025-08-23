package game;

import java.util.*;
import javax.swing.text.Position;

import threads.Neo;
import threads.Agent;

public class Board {
    private int rows;
    private int cols;
    private char[][] grid;
    private Neo neo;
    private Position phone;
    private List<Agent> agents;
    private List<Position> walls;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new char[rows][cols];
        this.agents = new ArrayList<>();
        this.walls = new ArrayList<>();
        initialize();   
    }

    private void initialize() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = '.';
            }
        }
        
        Random rand = new Random();
        for (int i = 0; i < (rows * cols * 0.15); i++) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            if (grid[r][c] == '.') {
                grid[r][c] = '#';
                walls.add(new Position(r, c));
            }
        }
        
        int r;
        int c;
        do {
            r = rand.nextInt(rows);
            c = rand.nextInt(cols);
        } while (grid[r][c] != '.');
        
        grid[r][c] = 'T';
        phone = new Position(r, c);

        do {
            r = rand.nextInt(rows);
            c = rand.nextInt(cols);
        } while (grid[r][c] != '.');
        
        grid[r][c] = 'N';
        neo = new Neo(r, c, this, phone, agents);

        int numAgents = 3 + rand.nextInt(3);
        for (int i = 0; i < numAgents; i++) {
            do {
                r = rand.nextInt(rows);
                c = rand.nextInt(cols);
            } while (grid[r][c] != '.');
            
            Agent agent = new Agent(r, c, this);
            grid[r][c] = 'A';
            agents.add(agent);
        }
        
    }

    public synchronized void placeEntity(int x, int y, char type) {
        if (grid[x][y] == '.') {
            grid[x][y] = type;
        }
    }

    public synchronized boolean validMovement(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols && 
               grid[row][col] != '#';
    }

    public synchronized boolean agentPosition(int row, int col) {
        for (Agent agent : agents) {
            if (agent.getRow() == row && agent.getCol() == col) {
                return true;
            }
        }
        return false;
    }

    public synchronized void updatePosition(int oldRow, int oldCol, 
                                               int newRow, int newCol, 
                                               char character) {
        if (oldRow >= 0 && oldRow < rows && oldCol >= 0 && oldCol < cols) {

            if (grid[oldRow][oldCol] != '#' && grid[oldRow][oldCol] != 'T') {
                grid[oldRow][oldCol] = '.';
            }
        }

        if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
            grid[newRow][newCol] = character;
        }
    }

    public synchronized void print() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("---------------------");
    }

    public Neo getNeo() {
        return neo;
    }
    
    public List<Agent> getAgents() {
        return agents;
    }
    
    public Position getPhonePosition() {
        return phone;
    }
    
    public char[][] getGrid() {
        return grid;
    }
    
    public class Position {
        public int row;
        public int col;
        
        public Position(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}


