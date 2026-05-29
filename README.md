# CatalogQL — Sistema de Consultas Dinámicas con GraphQL

Aplicación Full Stack desarrollada con React, Spring Boot y GraphQL para realizar consultas dinámicas mediante un único endpoint GraphQL.

## Tecnologías

| Capa          | Tecnología                   |
| ------------- | ---------------------------- |
| Frontend      | React 18                     |
| Backend       | Spring Boot + Spring GraphQL |
| Base de datos | H2                           |
| Comunicación  | GraphQL                      |

---

## Estructura del Proyecto

```plaintext
proyecto/
├── backend/
│   ├── config/
│   ├── model/
│   ├── observer/
│   ├── repository/
│   ├── resolver/
│   ├── service/
│   └── resources/graphql/
│       └── schema.graphqls
│
└── frontend/
    └── src/
        ├── components/
        ├── hooks/
        ├── queries/
        └── App.js
```

---

## Ejecución del Proyecto

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

GraphQL:

```plaintext
http://localhost:8080/graphql
```

GraphiQL:

```plaintext
http://localhost:8080/graphiql
```

### Frontend

```bash
cd frontend
npm install
npm start
```

```plaintext
http://localhost:3000
```

---

## Funcionalidades

* Consultas dinámicas con GraphQL
* Endpoint único `/graphql`
* Búsqueda de películas y libros
* Cards dinámicas en React
* Actualización automática de la interfaz
* Separación en capas y componentes reutilizables

---

## Patrón Observer

Implementado en backend y frontend para actualizar automáticamente los datos cuando cambia una consulta.

### Backend

* `QueryEventManager`
* `LoggerObserver`
* `MetricsObserver`

### Frontend

* `useState`
* `useEffect`
* `useQueryObserver`

---

## Patrón Factory Method

Implementado en React mediante `CardFactory`.

Dependiendo del tipo de dato recibido desde GraphQL, se renderiza:

* `MovieCard`
* `BookCard`

---

## Ejemplo de Query

```graphql
query {
  movies {
    title
    director
  }
}
```

---

## Arquitectura

```plaintext
React
   ↓
GraphQL Query
   ↓
Spring Boot
   ↓
Resolver
   ↓
Service
   ↓
Repository
   ↓
Database
```
