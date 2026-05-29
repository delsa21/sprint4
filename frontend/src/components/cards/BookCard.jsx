import React from "react";
import "./Cards.css";

// Factory Method para libros
function BookCard({ book, onSelect }) {
  return (
    <div className="card book-card" onClick={() => onSelect && onSelect(book)}>
      <div className="card-image-container">
        <div className="card-badge book-badge">LIBRO</div>
        <div className="card-rating">{book.rating?.toFixed(1) || "N/A"}</div>
      </div>

      <div className="card-body">
        <h3 className="card-title">{book.title}</h3>

        <div className="card-meta">
          {book.author && <span className="meta-item">{book.author}</span>}
          {book.genre && (
            <span className="meta-item genre-tag book-genre">{book.genre}</span>
          )}
          {book.pages && <span className="meta-item">{book.pages} págs</span>}
        </div>

        {book.description && (
          <p className="card-description">
            {book.description.length > 100
              ? book.description.substring(0, 100) + "..."
              : book.description}
          </p>
        )}

        {book.isbn && <div className="isbn">ISBN: {book.isbn}</div>}

        <div className="stars">
          {[1, 2, 3, 4, 5].map((n) => (
            <span
              key={n}
              className={
                n <= Math.round((book.rating || 0) / 2) ? "star filled" : "star"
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

export default BookCard;
