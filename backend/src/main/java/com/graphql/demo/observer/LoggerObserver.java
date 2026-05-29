package com.graphql.demo.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggerObserver implements QueryObserver {

    private static final Logger log = LoggerFactory.getLogger(LoggerObserver.class);

    @Override
    public void onQueryExecuted(String queryType, String queryParam, int resultCount) {
        log.info("[Observer::Logger] Query ejecutada → Tipo: '{}' | Parámetro: '{}' | Resultados: {}",
                queryType, queryParam, resultCount);
    }
}
