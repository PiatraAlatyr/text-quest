package test.quest.servlet;

import test.quest.model.GameState;
import test.quest.service.GameService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {
    private final GameService service = new GameService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        GameState state = (GameState) session.getAttribute("state");

        String action = req.getParameter("action");

        if ("restart".equals(action) && state != null) {
            state.restart();
        } else if (state == null) {
            String playerName = req.getParameter("playerName");
            state = new GameState(playerName);
            session.setAttribute("state", state);
        } else {
            String answer = req.getParameter("answer");
            service.processAnswer(state, answer);
        }

        req.setAttribute("question", service.getQuestion(state));
        req.getRequestDispatcher(state.isFinished() ? "result.jsp" : "game.jsp")
                .forward(req, resp);
    }
}
