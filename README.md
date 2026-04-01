# 📝 Blogging Platform API

> 🗺️ This project is built as part of the [roadmap.sh Backend Projects](https://roadmap.sh/projects/blogging-platform-api) series — a beginner-level project focused on RESTful API design, CRUD operations, and database integration.

A RESTful API for a personal blogging platform built with **Kotlin** and **Spring Boot**. It supports full CRUD operations on blog posts, search/filter functionality, and follows standard HTTP conventions for status codes and error handling.

---

## 📌 Overview

This API allows clients to create, read, update, and delete blog posts. It is built with a clean layered architecture (Controller → Service → Repository) backed by a relational database via Spring Data JPA.

```
Client  →  Blog API (Spring Boot + Kotlin)  →  Database
```

---

## 🚀 Features

- Create, read, update, and delete blog posts
- Filter posts by a search term across title, content, and category
- Proper HTTP status codes (`201`, `200`, `204`, `400`, `404`)
- Request body validation with meaningful error responses
- Clean layered architecture — Controller, Service, Repository
- Kotlin-first codebase — concise and expressive

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary language |
| Spring Boot | Application framework |
| Spring Data JPA | Database ORM |
| Maven | Build tool |
| MySQL / PostgreSQL | Relational database |

---

## 📋 Prerequisites

- JDK 17 or higher
- Maven 3.8+
- A running MySQL or PostgreSQL instance

---

## ⚙️ Setup & Configuration

**1. Clone the repository**

```bash
git clone https://github.com/Anubhav8176/Blog-api.git
cd Blog-api
```

**2. Configure the database**

Open `src/main/resources/application.properties` and update the database connection settings:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blogdb
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> ⚠️ Never commit credentials to version control. Use environment variables in production.

**3. Build the project**

```bash
./mvnw clean install
```

**4. Run the application**

```bash
./mvnw spring-boot:run
```

The server starts on `http://localhost:8080` by default.

---

## 📡 API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/posts` | Create a new blog post |
| `GET` | `/posts` | Get all blog posts |
| `GET` | `/posts?term={keyword}` | Filter posts by search term |
| `GET` | `/posts/{id}` | Get a single blog post |
| `PUT` | `/posts/{id}` | Update an existing blog post |
| `DELETE` | `/posts/{id}` | Delete a blog post |

---

### ➕ Create a Blog Post

```
POST /posts
Content-Type: application/json
```

**Request Body**

```json
{
  "title": "My First Blog Post",
  "content": "This is the content of my first blog post.",
  "category": "Technology",
  "tags": ["Tech", "Programming"]
}
```

**Response — `201 Created`**

```json
{
  "id": 1,
  "title": "My First Blog Post",
  "content": "This is the content of my first blog post.",
  "category": "Technology",
  "tags": ["Tech", "Programming"],
  "createdAt": "2021-09-01T12:00:00Z",
  "updatedAt": "2021-09-01T12:00:00Z"
}
```

**Response — `400 Bad Request`** (on validation failure)

```json
{
  "error": "Validation failed",
  "message": "Title must not be blank"
}
```

---

### ✏️ Update a Blog Post

```
PUT /posts/{id}
Content-Type: application/json
```

**Request Body**

```json
{
  "title": "My Updated Blog Post",
  "content": "This is the updated content.",
  "category": "Technology",
  "tags": ["Tech", "Programming"]
}
```

**Response — `200 OK`** | **`400 Bad Request`** | **`404 Not Found`**

---

### 🗑️ Delete a Blog Post

```
DELETE /posts/{id}
```

**Response — `204 No Content`** if deleted successfully  
**Response — `404 Not Found`** if the post does not exist

---

### 📖 Get a Single Blog Post

```
GET /posts/{id}
```

**Response — `200 OK`**

```json
{
  "id": 1,
  "title": "My First Blog Post",
  "content": "This is the content of my first blog post.",
  "category": "Technology",
  "tags": ["Tech", "Programming"],
  "createdAt": "2021-09-01T12:00:00Z",
  "updatedAt": "2021-09-01T12:00:00Z"
}
```

**Response — `404 Not Found`** if the post does not exist

---

### 📋 Get All Blog Posts

```
GET /posts
```

**Response — `200 OK`**

```json
[
  {
    "id": 1,
    "title": "My First Blog Post",
    "content": "This is the content of my first blog post.",
    "category": "Technology",
    "tags": ["Tech", "Programming"],
    "createdAt": "2021-09-01T12:00:00Z",
    "updatedAt": "2021-09-01T12:00:00Z"
  },
  {
    "id": 2,
    "title": "My Second Blog Post",
    "content": "This is the content of my second blog post.",
    "category": "Lifestyle",
    "tags": ["Life", "Health"],
    "createdAt": "2021-09-02T09:00:00Z",
    "updatedAt": "2021-09-02T09:00:00Z"
  }
]
```

---

### 🔍 Filter Blog Posts by Search Term

```
GET /posts?term={keyword}
```

Performs a wildcard search across the `title`, `content`, and `category` fields.

**Example**

```
GET /posts?term=tech
```

Returns all posts where title, content, or category contains "tech" (case-insensitive).

---

## 🗂️ Project Structure

```
Blog-api/
├── src/
│   └── main/
│       ├── kotlin/
│       │   └── com/example/blogapi/
│       │       ├── BlogApiApplication.kt       # App entry point
│       │       ├── controller/
│       │       │   └── PostController.kt       # REST endpoints
│       │       ├── service/
│       │       │   └── PostService.kt          # Business logic
│       │       ├── repository/
│       │       │   └── PostRepository.kt       # DB queries via JPA
│       │       └── model/
│       │           └── Post.kt                 # Entity / data model
│       └── resources/
│           └── application.properties          # App configuration
├── pom.xml
└── README.md
```

---

## 📐 Data Model

| Field | Type | Description |
|---|---|---|
| `id` | `Long` | Auto-generated primary key |
| `title` | `String` | Title of the blog post |
| `content` | `String` | Body/content of the post |
| `category` | `String` | Category label |
| `tags` | `List<String>` | List of tags |
| `createdAt` | `DateTime` | Timestamp of creation |
| `updatedAt` | `DateTime` | Timestamp of last update |

---

## 🔁 HTTP Status Code Reference

| Code | Meaning |
|---|---|
| `200 OK` | Request succeeded |
| `201 Created` | Resource successfully created |
| `204 No Content` | Resource successfully deleted |
| `400 Bad Request` | Validation error in request body |
| `404 Not Found` | Requested resource does not exist |

---

## 🗺️ roadmap.sh Project

This project is an implementation of the **Blogging Platform API** from [roadmap.sh](https://roadmap.sh/projects/blogging-platform-api), a community-driven platform with curated developer roadmaps and backend project challenges.

The project spec covers:
- Designing and building a RESTful API from scratch
- Implementing all standard HTTP methods — `GET`, `POST`, `PUT`, `DELETE`
- Handling status codes and error responses correctly
- Performing CRUD operations backed by a real database
- Implementing search/filter functionality across multiple fields

Check out the [full project brief](https://roadmap.sh/projects/blogging-platform-api) and [community solutions](https://roadmap.sh/projects/blogging-platform-api/solutions) for reference.

---

## 🔮 Roadmap

- [ ] Pagination for `GET /posts`
- [ ] Authentication & Authorization (JWT)
- [ ] Unit and integration tests
- [ ] Docker support
- [ ] Swagger / OpenAPI documentation

---

## 🤝 Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request.

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add some feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 👤 Author

**Anubhav**  
[GitHub](https://github.com/Anubhav8176)
