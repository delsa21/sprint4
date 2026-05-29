package com.graphql.demo.observer;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class MetricsObserver implements QueryObserver {

    private final Map<String, AtomicInteger> queryCounters = new HashMap<>();

    private final Map<String, AtomicInteger> resultCounters = new HashMap<>();

    @Override
    public void onQueryExecuted(String queryType, String queryParam, int resultCount) {
        queryCounters.computeIfAbsent(queryType, k -> new AtomicInteger(0))
                .incrementAndGet();

        resultCounters.computeIfAbsent(queryType, k -> new AtomicInteger(0))
                .addAndGet(resultCount);
    }

    public Map<String, Integer> getQueryCounts() {
        Map<String, Integer> result = new HashMap<>();
        queryCounters.forEach((k, v) -> result.put(k, v.get()));
        return result;
    }

    public int getTotalQueries() {
        return queryCounters.values().stream()
                .mapToInt(AtomicInteger::get)
                .sum();
    }
}
