package ch.supsi.memory.frontend.controller;

/*
 * this enum has every gameEvent to be communicate to those have to react at this
 * they also have a internal message to for those views who need to know throught
 * a String (in this case the feedbackView)
 */

public enum GameEvent {
    START("game.start"),
    CARD_FLIPPED("game.card.flipped"),
    MATCH_FOUND("game.match.found"),
    WRONG_PAIR("game.wrong.pair"),
    NEW_GAME("game.new"),
    LOAD_GAME("game.load"),
    QUIT_GAME("game.quit"),
    GAME_SAVED("game.saved"),
    LANGUAGE_CHANGED("preferences.language.changed"),
    CLUSTER_CHANGED("preferences.cluster.changed"),
    GAME_FINISHED("game.finished"),
    INVALID_FLIP("game.card.invalid.flip"),
    REFRESH("game.refresh"),
    LOAD_WINGAME("game.loadWin");

    private String translationKey;

    GameEvent(String translationKey) {
        this.translationKey = translationKey;
    }

    public String getMessage() {
        return TranslationController.getInstance().getTranslation(this.translationKey);
    }
}
