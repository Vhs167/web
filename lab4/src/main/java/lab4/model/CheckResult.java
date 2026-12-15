package lab4.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

public class CheckResult {

    BigDecimal x;
    BigDecimal y;
    BigDecimal r;
    boolean hit;
    ZonedDateTime date;
    long time;

    public CheckResult(BigDecimal x, BigDecimal y, BigDecimal r, boolean hit, ZonedDateTime date, long time) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.date = date;
        this.time = time;
    }

    public BigDecimal getX() {
        return x;
    }

    public BigDecimal getY() {
        return y;
    }

    public BigDecimal getR() {
        return r;
    }

    public boolean isHit() {
        return hit;
    }

    public ZonedDateTime getDate() {
        return date;
    }

    public long getTime() {
        return time;
    }
}
