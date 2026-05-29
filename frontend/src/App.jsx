import React, { useState, useEffect, useCallback } from "react";
import CardFactory from "./components/cards/CardFactory";
import SearchBar from "./components/ui/SearchBar";
import ActivityLog from "./components/ui/ActivityLog";
import { useQueryObserver } from "./hooks/useQueryObserver";
import {
  GET_ALL_MOVIES,
  GET_ALL_BOOKS,
  SEARCH_CATALOG,
  GET_CATALOG_STATS,
  executeQuery,
} from "./queries/catalogQueries";
import "./App.css";

// Patrón Observer: cuando cambia la query, useEffect notifica a los componentes
// Patrón Factory Method: CardFactory decide qué tipo de Card renderizar
function App() {
  const [category, setCategory] = useState("");
  const [searchTerm, setSearchTerm] = useState("");
  const [stats, setStats] = useState(null);
  const [observerLog, setObserverLog] = useState([]);

  const { data, loading, error, setQuery, addObserver } = useQueryObserver(
    GET_ALL_MOVIES,
    {},
  );
  useEffect(() => {
    const removeObserver = addObserver((newData, queryType) => {
      const resultCount = newData
        ? Object.values(newData).reduce(
            (acc, val) => (Array.isArray(val) ? acc + val.length : acc),
            0,
          )
        : 0;

      setObserverLog((prev) => [
        ...prev,
        {
          time: new Date().toLocaleTimeString(),
          queryType:
            queryType.length > 30
              ? queryType.substring(0, 27) + "..."
              : queryType,
          param: searchTerm || category || "todos",
          count: resultCount,
        },
      ]);
    });
    return removeObserver;
  }, [addObserver, searchTerm, category]);

  useEffect(() => {
    if (searchTerm && searchTerm.trim().length > 0) {
      setQuery(SEARCH_CATALOG, {
        term: searchTerm,
        category: category || null,
      });
    } else if (category === "MOVIE") {
      setQuery(GET_ALL_MOVIES, {});
    } else if (category === "BOOK") {
      setQuery(GET_ALL_BOOKS, {});
    } else {
      setQuery(GET_ALL_MOVIES, {});
    }
  }, [category, searchTerm, setQuery]);

  useEffect(() => {
    executeQuery(GET_CATALOG_STATS)
      .then((result) => setStats(result?.catalogStats))
      .catch(console.error);
  }, []);
  const normalizeResults = useCallback(() => {
    if (!data) return [];
    if (data.search) {
      return data.search.map((result) => ({
        type: result.type,
        data: result.type === "MOVIE" ? result.movie : result.book,
      }));
    }
    if (data.movies)
      return data.movies.map((movie) => ({ type: "MOVIE", data: movie }));
    if (data.books)
      return data.books.map((book) => ({ type: "BOOK", data: book }));
    return [];
  }, [data]);

  const [combinedData, setCombinedData] = useState([]);

  useEffect(() => {
    const normalized = normalizeResults();
    if (!searchTerm && !category) {
      executeQuery(GET_ALL_BOOKS, {})
        .then((bookData) => {
          const books = (bookData?.books || []).map((b) => ({
            type: "BOOK",
            data: b,
          }));
          const movies = normalized.filter((r) => r.type === "MOVIE");
          const merged = [];
          const maxLen = Math.max(movies.length, books.length);
          for (let i = 0; i < maxLen; i++) {
            if (movies[i]) merged.push(movies[i]);
            if (books[i]) merged.push(books[i]);
          }
          setCombinedData(merged);
        })
        .catch(() => setCombinedData(normalized));
    } else {
      setCombinedData(normalized);
    }
  }, [normalizeResults, searchTerm, category]);

  return (
    <div className="app">
      <header className="app-header">
        <h1 className="app-title">Catálogo</h1>
        <p className="app-subtitle">Consultas dinámicas con GraphQL</p>
      </header>

      <main className="app-main">
        <SearchBar
          onSearch={setSearchTerm}
          onCategoryChange={setCategory}
          currentCategory={category}
          stats={stats}
        />

        {loading && (
          <div className="loading-state">
            <div className="spinner"></div>
            <span>Cargando...</span>
          </div>
        )}

        {error && (
          <div className="error-state">
            <span>Error: {error}</span>
            <span className="error-hint">
              ¿Está corriendo el backend en localhost:8080?
            </span>
          </div>
        )}

        {!loading && !error && (
          <>
            <div className="results-header">
              <span className="results-count">
                {combinedData.length} resultado
                {combinedData.length !== 1 ? "s" : ""}
                {searchTerm && (
                  <>
                    {" "}
                    para "<strong>{searchTerm}</strong>"
                  </>
                )}
                {category && (
                  <> · {category === "MOVIE" ? " Películas" : "Libros"}</>
                )}
              </span>
            </div>

            {combinedData.length > 0 ? (
              <div className="cards-grid">
                {combinedData.map((item, index) => (
                  <CardFactory
                    key={`${item.type}-${item.data?.id || index}`}
                    type={item.type}
                    data={item.data}
                    onSelect={(item) => console.log("Seleccionado:", item)}
                  />
                ))}
              </div>
            ) : (
              <div className="empty-state">
                <p>No se encontraron resultados</p>
                {searchTerm && (
                  <p className="empty-hint">Intenta con otro término</p>
                )}
              </div>
            )}
          </>
        )}
      </main>
    </div>
  );
}

export default App;
