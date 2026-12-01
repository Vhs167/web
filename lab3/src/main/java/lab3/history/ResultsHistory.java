package lab3.history;

import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;

import jakarta.servlet.ServletContext;
import lab3.model.PointResult;

public class ResultsHistory {
    public static final String ATTR = "resultsHistory";

    private final Deque<PointResult> results = new ConcurrentLinkedDeque<>();

    public void add(PointResult point) {
        results.addFirst(point);
    }

    public List<PointResult> getAll() {
        return List.copyOf(results);
    }

    public static ResultsHistory from(ServletContext ctx) {
        return (ResultsHistory) ctx.getAttribute(ATTR);
    }
}
