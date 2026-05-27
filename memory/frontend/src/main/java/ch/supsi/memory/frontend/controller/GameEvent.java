package ch.supsi.memory.frontend.controller;

public enum GameEvent {
    CARD_FLIPPED("game.card.flipped"),
    MATCH_FOUND("game.match.found"),
    WRONG_PAIR("game.wrong.pair"),
    NEW_GAME("game.new"),
    LOAD_GAME("game.load"),
    QUIT_GAME("game.quit"),
    GAME_SAVED("game.saved"),
    LANGUAGE_CHANGED("preferences.language.changed"),
    CLUSTER_CHANGED("preferences.cluster.changed");

    private final String translationKey;

    GameEvent(String translationKey) {
        this.translationKey = translationKey;
    }

    public String getMessage() {
        return TranslationController.getInstance().getTranslation(this.translationKey);
    }
}
