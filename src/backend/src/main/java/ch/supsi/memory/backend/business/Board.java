package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

import java.util.List;
import java.util.Random;

public class Board {
    /**
     * Board will represent the actual board in the backend.
     * Modeled as an Array matrix of x rows and y columns, even though it will have a fixed size of 6x8.
     * Composed of Card objects.
     * The cluster size is passed as a parameter and with that, a Cluster object instanced to generate the deck.
     * With the generated deck will serve to populate the Card object's values inside the Board.
     *
     * A method to get a card from the Board is implemented, so that Cards are accessible from GameModel.
     * A method to get the whole board is implemented, so that the status of a saved board after loading from file system can be checked.
     */

    private final int rows;
    private final int columns;
    private final Cluster cluster;
    private final Card[][] grid;

    public Board(int rows, int columns, int clusterSize) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Card[rows][columns];
        this.cluster = new Cluster(clusterSize, rows, columns);
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public void build() throws ClusterSizeException {
        List<Character> deck = cluster.generateDeck();

        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.columns; j++) {
                Random random = new Random();
                int index = random.nextInt(deck.size());
                Character value = deck.get(index);
                this.grid[i][j] = new Card(value);
                deck.remove(index); // Once a letter is used, it is removed from deck.
            }
        }
    }

    public Card getCardFromGrid(int[] coords) {
        if (verifyCoords(coords))
            return this.grid[coords[0]][coords[1]];
        return null;
    }

    private boolean verifyCoords(int[] coords){
        if (coords[0] >= rows || coords[0] < 0)
            return false;
        else if (coords[1] >= columns || coords[1] < 0)
            return false;
        return true;
    }

    // For save / load
    public Card[][] getGrid() {
        return grid;
    }
}
