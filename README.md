# Todo List REST API

Простое RESTful API для управления списком задач, разработанное на Spring Boot и Java 17.

## Технологии

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 In-Memory Database
- Maven

## Сборка и запуск

### Требования
- Java 17
- Maven 3.6+

### Сборка
```bash
mvn clean package
```
### Запуск 
```bash
mvn spring-boot:run
```

### API Endpoints
## Создание задачи
POST /api/tasks
{
"title": "Task title",
"description": "Task description",
"completed": false
}

## Получение всех задач
GET /api/tasks

## Получение задачи по ID
GET /api/tasks/{id}

## Обновление задачи
PUT /api/tasks/{id}

{
"title": "Updated title",
"description": "Updated description",
"completed": true
}

## Удаление задачи
DELETE /api/tasks/{id}

### H2 Console
Для доступа к H2 Console перейдите по адресу: http://localhost:8080/h2-console

### Настройки подключения:

JDBC URL: jdbc:h2:mem:testdb

User Name: sa

Password: (оставить пустым)

## Тестирование
Для запуска тестов:

```bash
mvn test 
```
