package com.graphql.demo.observer;

/**
 * ============================================================
 * PATRÓN OBSERVER — Interfaz Observer (Suscriptor)
 * ============================================================
 * 
 * Define el contrato que deben cumplir todos los observadores
 * del sistema. Cuando ocurra un evento de consulta, el Subject
 * notificará a todos los observers registrados.
 * 
 * Aplicación: cuando se ejecuta una query dinámica en GraphQL,
 * los observadores pueden registrar logs, métricas, caché, etc.
 */
public interface QueryObserver {

    /**
     * Método que se invoca cuando ocurre un evento de consulta.
     * 
     * @param queryType  Tipo de query ejecutada (ej: "MOVIE_SEARCH", "BOOK_SEARCH")
     * @param queryParam Parámetro utilizado en la consulta
     * @param resultCount Número de resultados retornados
     */
    void onQueryExecuted(String queryType, String queryParam, int resultCount);
}
