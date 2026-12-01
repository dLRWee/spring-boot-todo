# To-Do

A simple Spring Boot web application for task management.

## How to run

You will need to have **Java 25+** and **Docker** installed.

1. **Clone the repository**
   
    ```bash
    git clone https://github.com/dLRWee/spring-boot-todo.git
    cd todo
    ```

2. **Start PostgreSQL**
   
    ```bash
    docker-compose up -d
    ```

3. **Run the application**
   
    ```bash
    ./mvnw spring-boot:run
    ```

4. **Open the application in your browser**

- **Main page:** [http://localhost:8080](http://localhost:8080)
- **Swagger:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/tasks` | Create a new task |
| `GET` | `/api/v1/tasks` | Get all tasks (supports `?sort=field,asc\|desc`) |
| `GET` | `/api/v1/tasks/{id}` | Get a task by ID |
| `PUT` | `/api/v1/tasks/{id}` | Update an existing task |
| `DELETE` | `/api/v1/tasks/{id}` | Delete a task |
