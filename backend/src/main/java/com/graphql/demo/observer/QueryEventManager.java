package com.graphql.demo.observer;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class QueryEventManager implements QuerySubject {

    private final List<QueryObserver> observers = new ArrayList<>();

    public QueryEventManager(List<QueryObserver> observers) {
        this.observers.addAll(observers);
    }

    @Override
    public void addObserver(QueryObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(QueryObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String queryType, String queryParam, int resultCount) {
        for (QueryObserver observer : observers) {
            observer.onQueryExecuted(queryType, queryParam, resultCount);
        }
    }
}
