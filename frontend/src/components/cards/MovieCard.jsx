import React from "react";
import "./Cards.css";

// Factory Method para películas
function MovieCard({ movie, onSelect }) {
  return (
    <div
      className="card movie-card"
      onClick={() => onSelect && onSelect(movie)}
    >
      <div className="card-image-container">
        <div className="card-badge movie-badge">PELÍCULA</div>
        <div className="card-rating">{movie.rating?.toFixed(1) || "N/A"}</div>
      </div>

      <div className="card-body">
        <h3 className="card-title">{movie.title}</h3>

        <div className="card-meta">
          {movie.director && (
            <span className="meta-item">{movie.director}</span>
          )}
          {movie.genre && (
            <span className="meta-item genre-tag movie-genre">
              {movie.genre}
            </span>
          )}
          {movie.duration && (
            <span className="meta-item">{movie.duration} min</span>
          )}
        </div>

        {movie.description && (
          <p className="card-description">
            {movie.description.length > 100
              ? movie.description.substring(0, 100) + "..."
              : movie.description}
          </p>
        )}

        <div className="stars">
          {[1, 2, 3, 4, 5].map((n) => (
            <span
              key={n}
              className={
                n <= Math.round((movie.rating || 0) / 2)
                  ? "star filled"
                  : "star"
              }
            >
              ★
            </span>
          ))}
        </div>
      </div>
    </div>
  );
}

export default MovieCard;
