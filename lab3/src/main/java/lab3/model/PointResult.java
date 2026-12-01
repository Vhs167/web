package lab3.model;

import java.io.Serializable;
import java.time.Instant;
import java.math.BigDecimal;

public class PointResult implements Serializable {
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r;
    private final String currentTime = Instant.now().toString();
    private boolean hit;
    private long executionTime;
    private String source;

    public PointResult(BigDecimal x, BigDecimal y, BigDecimal r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }

    public PointResult(){}

    public BigDecimal getR() {
        return r;
    }

    public BigDecimal getY() {
        return y;
    }

    public BigDecimal getX() {
        return x;
    }

    public boolean isHit() {
        return hit;
    }

    public String getSource() {
        return source;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public String getCurrentTime() {
        return currentTime;
    }

    public void setHit(boolean hit) {
        this.hit = hit;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }
}
