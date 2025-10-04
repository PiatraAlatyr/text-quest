package test.quest.service;

import test.quest.model.GameState;

public class GameService {

    public String getQuestion(GameState state) {
        switch (state.getStep()) {
            case 1:
                return "You are at the entrance to ancient ruins. Should you go (1) into the dark hall or (2) up the illuminated staircase?";
            case 2:
                return "There's a guard in the corridor in front of you. Will you (1) fight or (2) try to hide?";
            case 3:
                return "You've found an altar with an artifact. Take the artifact (1) or pass by (2)?";
            default:
                return "Game over";
        }
    }

    public void processAnswer(GameState state, String answer) {
        int step = state.getStep();
        boolean success = false;
        if (step == 1 && "1".equals(answer)) success = true;
        if (step == 2 && "2".equals(answer)) success = true;
        if (step == 3 && "1".equals(answer)) success = true;

        state.nextStep(success);
    }
}
