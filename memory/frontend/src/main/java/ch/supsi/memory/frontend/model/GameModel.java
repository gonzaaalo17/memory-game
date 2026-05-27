package ch.supsi.memory.frontend.model;

import ch.supsi.memory.backend.application.GameController;

// TODO: add some fields and methods to permit all the view interrogate him during their update method

public class GameModel extends AbstractModel implements GameEventHandler, PlayerEventHandler{
    // singleton
    private static GameModel myself;

    //backend link
    final private GameController backend;

    private int[] lastFlippedCell;

    protected GameModel() {
        super();
        this.backend = GameController.getInstance();
    }

    public static GameModel getInstance() {
        if (myself == null) {
            myself = new GameModel();
        }

        return myself;
    }

    // TODO: ad ogni comando chiami anche il backend per propagare il comando verso il backend

    @Override
    public void startApplication() {
        this.backend.startApplication();
    }

    @Override
    public boolean newGame() {
        // TODO: qui aggiorni lo stato dei fields che serviranno alle view per aggionrarsi (es. messaggeFeedBack = "nuovapartita iniziata")
        System.out.println("NUOVA PARTITA CLICCATO");
        return true;
    }

    @Override
    public boolean save() {
        // TODO: qui aggiorni lo stato dei fields che serviranno alle view per aggionrarsi
        System.out.println("SALVA PARTITA CLICCATO");
        return true;
    }

    //usa il backend per performare l'operazione
    @Override
    public boolean load() {
        // TODO: qui aggiorni lo stato dei fields che serviranno alle view per aggionrarsi
        System.out.println("CARICA PARTITA CLICCATO");
        return true;
    }

    @Override
    public boolean quit() {
        // TODO: qui aggiorni lo stato dei fields che serviranno alle view per aggionrarsi
        System.out.println("FINISCI LA PARTITA CLICCATO");
        return true;
    }


    @Override
    public boolean flip(int[] coords) {
        System.out.println("FLIP CELLA "+coords[0]+":"+coords[1] +" CLICCATO");

        // set last flipped cell
        this.lastFlippedCell = new int[] {coords[0], coords[1]};

        // delegate the work to the backend
        if (this.backend.flip(coords)) {
            // for demo purpose we print the cell coordinates to stdout
            System.out.println("last flipped cell...(" + lastFlippedCell[0] + "," + lastFlippedCell[1] + ")");
        }

        // return
        return true;
    }

    public char getCardValue(int row, int col) {
        return this.backend.getCardValue(new int[]{row, col});
    }
}
