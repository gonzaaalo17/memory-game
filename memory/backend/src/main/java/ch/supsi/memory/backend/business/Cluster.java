package ch.supsi.memory.backend.business;

import ch.supsi.memory.backend.dataaccess.ClusterSizeException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Cluster {
    /**
     * Cluster is in charge of creating the deck for Card values.
     * Based on the cluster size given, will create through method generateDeck a list
     * of values for each card in the board.
     * This is achieved by dividing the board size with cluster size, so that we get the amount of groups
     * that should be present on the board. For example for a 6x8 board and cluster size = 3
     * board size / cluster size = 48 / 3 = 16 groups of 3.
     * Therefore, deck generated:
     * [
     * A,A,A,
     * B,B,B,
     * C,C,C,
     * .... up to 16 rows totaling 48 chars
     * ]
     * This is done like this, so exactly one value goes with exactly one card and deck goes emptying
     * until 0, which means evcery card in the board has a value.
     *
     * TAKE INTO ACCOUNT: This only works if board size % cluster size == 0
     * So an exception has to be thrown if this is not fulfilled.
     * Since the grid size is fixed, this could be handled by FileManager, but it is more flexible to size change to throw it here.
     * Exception should probably be propagated all the way to frontend and show a Message Dialog in GUI or message in CLI.
     */


    private final int clusterSize;
    private final int boardSize;

    public Cluster(int clusterSize, int rows, int columns) {
        this.boardSize = rows * columns;
        this.clusterSize = clusterSize;
    }

    // Creates a list with all the alphabet letters
    private List<Character> getUpperCaseAlphabet() {
        return IntStream.rangeClosed('A', 'Z')
                .mapToObj(c -> (char) c)
                .collect(Collectors.toList());
    }

    public List<Character> generateDeck() throws ClusterSizeException {
        // Validate cluster size
        this.validateCluster();

        int groups = this.boardSize / this.clusterSize;
        List<Character> abc = this.getUpperCaseAlphabet();
        List<Character> deck = new ArrayList<>();

        for (int i = 0; i < groups; i++) {
            Character letter = abc.get(i);
            for (int j = 0; j < this.clusterSize; j++) {
                deck.add(letter);
            }
        }

        // Shuffles the original order of deck (a letter will then be randomly chosen)
        Collections.shuffle(deck);
        return deck;
    }

    // Additional check in case board game or clusters are changed
    private void validateCluster() throws ClusterSizeException {
        if (this.boardSize % this.clusterSize != 0) {
            throw new ClusterSizeException(this.clusterSize);
        }
    }
}
