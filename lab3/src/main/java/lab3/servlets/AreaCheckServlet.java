package lab3.servlets;


import jakarta.servlet.DispatcherType;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lab3.history.ResultsHistory;
import lab3.model.PointResult;
import lab3.utils.CheckHitUtil;
import lab3.utils.ValidateUtil;
import java.io.IOException;
import java.util.Map;

public class AreaCheckServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException{
        if (req.getDispatcherType() != DispatcherType.FORWARD) {
            resp.sendRedirect(req.getContextPath() + "/controller");
            return;
        }

        req.setCharacterEncoding("UTF-8");

        long startTime = System.nanoTime();

        PointResult point =(PointResult) req.getAttribute("point");

        String error = ValidateUtil.validateRequest(point);

        if (error != null) {
            sendError(req, resp, HttpServletResponse.SC_BAD_REQUEST, error);
            return;
        }

        boolean isHit = CheckHitUtil.checkHit(point.getX(), point.getY(), point.getR());
        long executionTime = System.nanoTime() - startTime;

        point.setHit(isHit);
        point.setExecutionTime(executionTime);

        ResultsHistory.from(getServletContext()).add(point);

        Map<String, Object> result = Map.of(
                "x", point.getX().toPlainString(),
                "y", point.getY().toPlainString(),
                "r", point.getR().toPlainString(),
                "hit", point.isHit(),
                "currentTime", point.getCurrentTime(),
                "executionTime", point.getExecutionTime()
        );

        HttpSession session = req.getSession();
        session.setAttribute("lastResult", result);
        session.setAttribute("showResultFlag", true);


        req.getRequestDispatcher("/WEB-INF/views/result.jsp").forward(req, resp);
    }

    private void sendError(HttpServletRequest req, HttpServletResponse resp, int status, String message) throws ServletException, IOException {
        resp.setStatus(status);
        req.setAttribute("error", message);
        req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
    }
}
