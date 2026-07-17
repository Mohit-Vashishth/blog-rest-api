# Blog REST API

Hey there! This is a simple Blog backend project built using Spring Boot. I made this as a learning project to understand how Spring Boot works, how to use Spring Security with JWT tokens, and how to write REST APIs with database relationships.

## Features

- **Users & Auth:** Register new users and login to get a JWT token. Passwords are encrypted using BCrypt.
- **Categories:** Organize posts under categories like "Tech", "Travel", or "Food".
- **Posts:** Create, view, edit, and delete posts. Supports pagination, sorting, search by title keyword, and filtering by category.
- **Comments:** Leave comments on posts.
- **Security:** You can only edit or delete your own posts and comments. All endpoints except register/login require the JWT token.
- **API Docs:** Interactive Swagger UI documentation.

## Tech Stack

- Java 17
- Spring Boot 3.3.6
- Spring Security + JWT
- Spring Data JPA + Hibernate
- MySQL Database
- Lombok (to save writing boilerplate getters/setters)
- Bean Validation
- Swagger/OpenAPI (Springdoc)
- Maven

## Database Schema

The database has 4 tables:
1. `users` (id, name, email, password, created_at)
2. `categories` (id, name, description)
3. `posts` (id, title, content, user_id, category_id, created_at, updated_at)
4. `comments` (id, content, post_id, user_id, created_at)

## API Endpoints Table

| Category | Endpoint | HTTP Method | Auth Required | Description |
|---|---|---|---|---|
| **Auth** | `/api/auth/register` | POST | No | Register a new user |
| | `/api/auth/login` | POST | No | Login and get JWT token |
| **Categories** | `/api/categories` | POST | Yes | Create a new category |
| | `/api/categories` | GET | Yes | Get all categories |
| | `/api/categories/{id}` | GET | Yes | Get category by ID |
| | `/api/categories/{id}` | DELETE | Yes | Delete category |
| **Posts** | `/api/posts` | POST | Yes | Create a new post |
| | `/api/posts` | GET | Yes | Get paginated posts (e.g. `?page=0&size=10`) |
| | `/api/posts/{id}` | GET | Yes | Get post by ID |
| | `/api/posts/category/{categoryId}`| GET | Yes | Get all posts under a category |
| | `/api/posts/search` | GET | Yes | Search posts by keyword in title (e.g. `?keyword=tech`) |
| | `/api/posts/{id}` | PUT | Yes | Update post (only post owner) |
| | `/api/posts/{id}` | DELETE | Yes | Delete post (only post owner) |
| **Comments** | `/api/posts/{postId}/comments`| POST | Yes | Add a comment to a post |
| | `/api/posts/{postId}/comments`| GET | Yes | Get all comments of a post |
| | `/api/comments/{id}` | DELETE | Yes | Delete comment (only comment owner) |

## How to Run the Project

1. Make sure you have MySQL running and create a database named `blog_db`.
2. Open `src/main/resources/application.properties` and change the MySQL username and password if they are different from `root` / `root`.
3. Open your terminal in the project root folder.
4. Run this command to start the application:
   ```cmd
   mvnw spring-boot:run
   ```
5. The application will start on `http://localhost:8080`.

## Swagger UI

Once the application is running, you can access the interactive API docs at:
- http://localhost:8080/swagger-ui/index.html

You can register, login, copy the token, click the **Authorize** button in Swagger, paste it as a Bearer token, and test all APIs directly!
