package com.graphql.demo.observer;

public interface QuerySubject {

    void addObserver(QueryObserver observer);

    void removeObserver(QueryObserver observer);

    void notifyObservers(String queryType, String queryParam, int resultCount);
}
