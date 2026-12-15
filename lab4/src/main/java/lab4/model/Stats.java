package lab4.model;

import java.time.ZonedDateTime;

public class Stats {
    private int size;
    private int hits;
    private ZonedDateTime lastClear;

    public Stats(int size, int hits, ZonedDateTime lastClear) {
        this.size = size;
        this.hits = hits;
        this.lastClear = lastClear;
    }

    public int getSize() {
        return size;
    }

    public int getHits() {
        return hits;
    }

    public ZonedDateTime getLastClear() {
        return lastClear;
    }
}
