import React from "react";
import MovieCard from "./MovieCard";
import BookCard from "./BookCard";

// Patrón Factory Method
function CardFactory({ type, data, onSelect }) {
  switch (type?.toUpperCase()) {
    case "MOVIE":
      return <MovieCard movie={data} onSelect={onSelect} />;
    case "BOOK":
      return <BookCard book={data} onSelect={onSelect} />;
    default:
      return (
        <div
          style={{
            padding: "1rem",
            border: "1px dashed #ccc",
            borderRadius: "8px",
            color: "#aaa",
          }}
        >
          Tipo desconocido: {type}
        </div>
      );
  }
}

export default CardFactory;
