package test.quest.model;

import java.io.Serializable;

public class GameState implements Serializable {
    private String playerName;
    private int step;
    private boolean finished;
    private boolean won;
    private int gamesPlayed;

    public GameState(String playerName) {
        this.playerName = playerName;
        this.step = 1;
        this.finished = false;
        this.gamesPlayed = 0;
    }

    public String getPlayerName() { return playerName; }
    public int getStep() { return step; }
    public boolean isFinished() { return finished; }
    public boolean isWon() { return won; }
    public int getGamesPlayed() { return gamesPlayed; }

    public void nextStep(boolean success) {
        if (!success) {
            finished = true;
            won = false;
            gamesPlayed++;
        } else if (step == 3) {
            finished = true;
            won = true;
            gamesPlayed++;
        } else {
            step++;
        }
    }

    public void restart() {
        this.step = 1;
        this.finished = false;
        this.won = false;
    }
}
