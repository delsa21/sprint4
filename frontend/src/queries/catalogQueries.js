// Queries GraphQL centralizadas - src/queries/catalogQueries.js

const GRAPHQL_ENDPOINT = 'http://localhost:8080/graphql';

export async function executeQuery(query, variables = {}) {
  const response = await fetch(GRAPHQL_ENDPOINT, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', 'Accept': 'application/json' },
    body: JSON.stringify({ query, variables }),
  });

  if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);

  const data = await response.json();
  if (data.errors) throw new Error(data.errors[0].message);

  return data.data;
}

export const GET_ALL_MOVIES = `
  query GetAllMovies {
    movies {
      id title description director duration genre rating imageUrl category createdAt
    }
  }
`;

export const GET_ALL_BOOKS = `
  query GetAllBooks {
    books {
      id title description author pages genre rating isbn imageUrl category createdAt
    }
  }
`;

export const SEARCH_CATALOG = `
  query SearchCatalog($term: String!, $category: String) {
    search(term: $term, category: $category) {
      type
      movie { id title description director duration genre rating imageUrl category }
      book  { id title description author pages genre rating isbn imageUrl category }
    }
  }
`;

export const GET_MOVIES_BY_GENRE = `
  query GetMoviesByGenre($genre: String!) {
    moviesByGenre(genre: $genre) {
      id title description director duration genre rating imageUrl
    }
  }
`;

export const GET_BOOKS_BY_AUTHOR = `
  query GetBooksByAuthor($author: String!) {
    booksByAuthor(author: $author) {
      id title description author pages genre rating isbn imageUrl
    }
  }
`;

export const GET_MOVIES_BY_RATING = `
  query GetMoviesByRating($minRating: Float!) {
    moviesByRating(minRating: $minRating) {
      id title description director duration genre rating imageUrl
    }
  }
`;

export const GET_CATALOG_STATS = `
  query GetCatalogStats {
    catalogStats {
      totalMovies totalBooks averageMovieRating averageBookRating genres
    }
  }
`;

export const ADD_MOVIE = `
  mutation AddMovie($title: String!, $description: String, $director: String, $duration: Int, $genre: String, $rating: Float) {
    addMovie(title: $title, description: $description, director: $director, duration: $duration, genre: $genre, rating: $rating) {
      id title director genre rating
    }
  }
`;

export const ADD_BOOK = `
  mutation AddBook($title: String!, $description: String, $author: String, $pages: Int, $genre: String, $rating: Float, $isbn: String) {
    addBook(title: $title, description: $description, author: $author, pages: $pages, genre: $genre, rating: $rating, isbn: $isbn) {
      id title author genre rating
    }
  }
`;
