import { useState, useEffect, useCallback, useRef } from "react";
import { executeQuery } from "../queries/catalogQueries";

// Patrón Observer implementado con hooks de React
export function useQueryObserver(query, variables = {}) {
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [queryConfig, setQueryConfig] = useState({ query, variables });

  const observersRef = useRef([]);

  // Registrar un observer externo
  const addObserver = useCallback((observerFn) => {
    if (!observersRef.current.includes(observerFn)) {
      observersRef.current.push(observerFn);
    }
    return () => {
      observersRef.current = observersRef.current.filter(
        (fn) => fn !== observerFn,
      );
    };
  }, []);

  // Notificar a todos los observers registrados
  const notifyObservers = useCallback((newData, queryType) => {
    observersRef.current.forEach((fn) => fn(newData, queryType));
  }, []);

  // Cambiar la query dinámicamente
  const setQuery = useCallback((newQuery, newVariables = {}) => {
    setQueryConfig({ query: newQuery, variables: newVariables });
  }, []);

  // Observer principal
  useEffect(() => {
    if (!queryConfig.query) return;
    let cancelled = false;

    const fetchData = async () => {
      setLoading(true);
      setError(null);
      try {
        const result = await executeQuery(
          queryConfig.query,
          queryConfig.variables,
        );
        if (!cancelled) {
          setData(result);
          notifyObservers(result, queryConfig.query);
        }
      } catch (err) {
        if (!cancelled) setError(err.message);
      } finally {
        if (!cancelled) setLoading(false);
      }
    };

    fetchData();
    return () => {
      cancelled = true;
    };
  }, [queryConfig, notifyObservers]);

  return { data, loading, error, setQuery, addObserver };
}
