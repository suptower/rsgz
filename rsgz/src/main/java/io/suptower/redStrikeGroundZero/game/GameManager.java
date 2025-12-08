package io.suptower.redStrikeGroundZero.game;

import io.suptower.redStrikeGroundZero.RedStrikeGroundZero;

public class GameManager {

    private final RedStrikeGroundZero plugin;
    private GameState state;

    public GameManager(RedStrikeGroundZero plugin) {
        this.plugin = plugin;
        this.state = new GameState();
    }

    public void setState(GameState newState) {
        this.state = newState;
        plugin.getLogger().info("[GameManager] State changed to " + newState);
    }

    public GameState getState() {
        return state;
    }

    public GameState.GamePhase getCurrentPhase() {
        return state.getCurrentPhase();
    }

    public void startGame() {
        GameState.GamePhase newPhase = GameState.GamePhase.DROP;
        state.setCurrentPhase(newPhase);
        plugin.getLogger().info("[GameManager] Game started!");
    }

}
