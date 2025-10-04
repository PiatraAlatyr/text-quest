package test.quest.service;

import test.quest.model.GameState;
import org.junit.Assert;
import org.junit.Test;

public class GameServiceTest {
    private final GameService service = new GameService();

    @Test
    public void testWinScenario() {
        GameState state = new GameState("Test");
        service.processAnswer(state, "1");
        service.processAnswer(state, "2");
        service.processAnswer(state, "1");

        Assert.assertTrue(state.isFinished());
        Assert.assertTrue(state.isWon());
    }

    @Test
    public void testLoseScenario() {
        GameState state = new GameState("Test");
        service.processAnswer(state, "2");

        Assert.assertTrue(state.isFinished());
        Assert.assertFalse(state.isWon());
    }
}
