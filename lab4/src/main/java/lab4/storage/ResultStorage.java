package lab4.storage;

import jakarta.annotation.PostConstruct;
import lab4.model.CheckResult;
import lab4.model.Stats;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class ResultStorage {
    private List<CheckResult> results = new ArrayList<>();
    private ZonedDateTime lastClear;
    private ZonedDateTime startedAt;

    @PostConstruct
    void init() {
        startedAt = ZonedDateTime.now();
    }


    public synchronized void add(CheckResult checkResult) {
        results.add(checkResult);
    }

    public synchronized List<CheckResult> getAll() {
        List<CheckResult> copy = new ArrayList<>(results);
        Collections.reverse(copy);
        return copy;
    }

    public synchronized Stats getStats() {
        int hits = 0;
        for(CheckResult result : results) {
            if(result.isHit()) {
                hits++;
            }
        }
        return new Stats(results.size(), hits, lastClear);
    }

    public synchronized void clear() {
        results.clear();
        lastClear = ZonedDateTime.now();
    }




}
