package lab3.servlets;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lab3.history.ResultsHistory;
import lab3.model.PointResult;

import java.io.BufferedReader;
import java.io.IOException;

public class ControllerServlet extends HttpServlet {

    private static final Gson GSON = new Gson();

    @Override
    public void init() {
        ServletContext context = getServletContext();
        if (context.getAttribute(ResultsHistory.ATTR) == null) {
            context.setAttribute(ResultsHistory.ATTR, new ResultsHistory());
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("clear".equals(req.getParameter("action"))) {
            req.getSession().removeAttribute("showResultFlag");
            req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req, resp);
            return;
        }

        Boolean showResult = (Boolean) req.getSession().getAttribute("showResultFlag");
        if (Boolean.TRUE.equals(showResult)) {
            req.getRequestDispatcher("/WEB-INF/views/result.jsp").forward(req, resp);
        }

        else {
            req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        PointResult point = null;
        String contentType = req.getContentType();

        if (contentType != null && contentType.startsWith("application/json")) {
            try (BufferedReader reader = req.getReader()) {
                point = GSON.fromJson(reader, PointResult.class);
            } catch (JsonParseException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                req.setAttribute("error", "Некорректный JSON");
                req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
                return;
            }
        }

        boolean hasPoint = point != null
                && point.getX() != null
                && point.getY() != null
                && point.getR() != null;

        if (hasPoint) {
            req.setAttribute("point", point);
            req.getRequestDispatcher("/check").forward(req, resp);
        } else {
            req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req, resp);
        }
    }
}
