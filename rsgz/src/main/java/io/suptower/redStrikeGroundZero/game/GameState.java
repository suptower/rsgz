package io.suptower.redStrikeGroundZero.game;

public class GameState {
    public enum GamePhase {
        LOBBY,
        DROP,
        FARMING,
        SHRINKING,
        ENDGAME,
        FINISHED
    }

    private GamePhase currentPhase;

    public GameState() {
        this.currentPhase = GamePhase.LOBBY;
    }

    public GamePhase getCurrentPhase() {
        return currentPhase;
    }

    public void setCurrentPhase(GamePhase newPhase) {
        this.currentPhase = newPhase;
    }
}
