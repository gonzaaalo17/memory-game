package ch.supsi.memory.backend.business;

public class Card {
    /**
     * This class models a single card.
     * The idea is that the board is going to be represented as a Card object matrix,
     * So this is each single element of the board.
     * It has a value: a letter or "?" depending on the state
     * And state.
     * State HIDDEN show value "?" on update
     * State FLIPPED and MATCHED show letter on update.
     * The idea is that the board will be  a list of states, so that it is easy to save current state
     */

    private final Character value;
    public State state;
    enum State {HIDDEN, FLIPPED, MATCHED}

    public Card(Character value) {
        this.value = value;
        this.state = State.HIDDEN;
    }

    public State getState() {
        return this.state;
    }

    // So that upon resolution, we are able to change state to MATCHED
    public void setState(State newState) {
        this.state = newState;
    }

    // DEBUG for testing
    public Character showValue() {
        return this.value;
    }

    public Character getValue() {
        if (this.state == State.FLIPPED || this.state == State.MATCHED) {
            return this.value;
        }
        return '?';
    }

    // On flip, state is changed, so that card is shown
    public void flip() {
        if (this.state == State.HIDDEN) {
            this.state = State.FLIPPED;
        }
    }

    public boolean getFlipped(){
        return this.state == State.FLIPPED;
    }

    public void setHidden(){
        setState(State.HIDDEN);
    }
}
