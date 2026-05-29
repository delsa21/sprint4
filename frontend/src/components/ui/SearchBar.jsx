import React, { useState } from "react";
import "./SearchBar.css";
function SearchBar({ onSearch, onCategoryChange, currentCategory, stats }) {
  const [term, setTerm] = useState("");

  const handleSearch = (e) => {
    e.preventDefault();
    onSearch(term);
  };

  const categories = [
    { value: "", label: "Todo" },
    { value: "MOVIE", label: "Películas" },
    { value: "BOOK", label: "Libros" },
  ];

  return (
    <div className="searchbar-container">
      {stats && (
        <div className="stats-bar">
          <span className="stat">{stats.totalMovies} películas</span>
          <span className="stat-divider">·</span>
          <span className="stat">{stats.totalBooks} libros</span>
          {stats.averageMovieRating && (
            <>
              <span className="stat-divider">·</span>
              <span className="stat">
                Promedio: {stats.averageMovieRating.toFixed(1)}
              </span>
            </>
          )}
        </div>
      )}

      <div className="category-filters">
        {categories.map((cat) => (
          <button
            key={cat.value}
            className={`category-btn ${currentCategory === cat.value ? "active" : ""}`}
            onClick={() => onCategoryChange(cat.value)}
          >
            {cat.label}
          </button>
        ))}
      </div>

      <form className="search-form" onSubmit={handleSearch}>
        <div className="search-input-wrapper">
          <span className="search-icon">+</span>
          <input
            type="text"
            className="search-input"
            placeholder="Buscar por título, director, autor, género..."
            value={term}
            onChange={(e) => setTerm(e.target.value)}
          />
          {term && (
            <button
              type="button"
              className="clear-btn"
              onClick={() => {
                setTerm("");
                onSearch("");
              }}
            >
              ✕
            </button>
          )}
        </div>
        <button type="submit" className="search-btn">
          Buscar
        </button>
      </form>
    </div>
  );
}

export default SearchBar;
