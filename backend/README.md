# Backend - Spring Boot Authentication Service

## 🚀 Быстрый старт

```bash
# 1. Создайте базу данных
sudo -u postgres psql -c "CREATE DATABASE auth_db;"

# 2. Соберите проект
mvn clean install -DskipTests

# 3. Запустите
mvn spring-boot:run
```

**Swagger UI:** http://localhost:8080/swagger-ui.html

## 📋 Требования

- **Java 21 JDK** (обязательно JDK, не JRE!)
- **Maven 3.8+**
- **PostgreSQL 14+**

### Проверка установки
```bash
java -version    # должна быть 21
javac -version   # должна быть 21 (если нет - установите JDK!)
mvn -v
```

## 🏗️ Архитектура

### Слои приложения

1. **Controller Layer** - REST API endpoints с Swagger аннотациями
2. **Service Layer** - Бизнес-логика (интерфейс + реализация)
3. **Repository Layer** - Работа с базой данных (Spring Data JPA)
4. **Entity Layer** - JPA сущности с Lombok
5. **DTO Layer** - Объекты передачи данных с валидацией
6. **Mapper Layer** - MapStruct для маппинга Entity ↔ DTO
7. **Security Layer** - JWT фильтры и Spring Security конфигурация
8. **Config Layer** - Конфигурация (Security, OpenAPI, CORS)

## 🔑 Основные компоненты

### Services
- **`JwtService`** / `JwtServiceImpl` - Генерация и валидация JWT токенов
- **`AuthService`** / `AuthServiceImpl` - Регистрация и вход пользователей
- **`UserService`** / `UserServiceImpl` - CRUD операции с пользователями
- **`CustomUserDetailsService`** - Загрузка пользователя для Spring Security

### Security
- **`SecurityConfig`** - Конфигурация Spring Security с JWT
- **`JwtAuthenticationFilter`** - Фильтр для проверки JWT токенов в каждом запросе
- **BCrypt** - Хеширование паролей (Spring Security)

### Configuration
- **`OpenApiConfig`** - Конфигурация Swagger/OpenAPI 3
- **CORS** - Настроен для frontend (localhost:3000, localhost:5173)

### DTOs с валидацией
- **`RegisterRequestDto`** - валидация email, имени, пароля (мин. 8 символов)
- **`LoginRequestDto`** - валидация email и пароля
- **`AuthResponseDto`** - ответ с JWT токеном и данными пользователя
- **`UserDto`** - информация о пользователе без пароля

### Exception Handling
- `GlobalExceptionHandler` - Централизованная обработка ошибок
- Кастомные исключения (UserNotFoundException, EmailAlreadyExistsException)
- Валидация с помощью Bean Validation

## База данных

### Таблица users
```sql
- id (BIGSERIAL, PK)
- first_name (VARCHAR)
- last_name (VARCHAR)
- email (VARCHAR, UNIQUE)
- password (VARCHAR, hashed)
- role (VARCHAR)
- enabled (BOOLEAN)
- account_non_locked (BOOLEAN)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
- last_login_at (TIMESTAMP)
```

## Конфигурация

### application.yml
- Настройки базы данных
- JWT секрет и время жизни токена
- Настройки Hibernate
- Логирование

### application-prod.yml
- Production конфигурация
- Использование переменных окружения

## 🚀 Запуск

### Development режим
```bash
mvn spring-boot:run
```

### Production режим
```bash
# С переменными окружения
export DATABASE_URL=jdbc:postgresql://your-host:5432/auth_db
export DATABASE_USERNAME=your_user
export DATABASE_PASSWORD=your_password
export JWT_SECRET=your-256-bit-secret-key

mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

### Сборка JAR
```bash
mvn clean package -DskipTests
java -jar target/auth-service-0.0.1-SNAPSHOT.jar
```

## 📖 API Documentation

После запуска приложения:
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

В Swagger UI можно:
1. Просмотреть все endpoints
2. Протестировать API
3. Авторизоваться с JWT (кнопка "Authorize")

## 🧪 Тестирование

```bash
# Запуск всех тестов
mvn test

# Запуск с покрытием
mvn test jacoco:report
```

## 🐛 Решение проблем

### Ошибка: `release version 21 not supported`
**Причина:** Установлен только JRE или старая версия Java

**Решение:**
```bash
sudo apt install openjdk-21-jdk-headless
javac -version  # должна показать 21
```

### Ошибка: `Connection refused` к PostgreSQL
**Причина:** PostgreSQL не запущен или неверные настройки

**Решение:**
```bash
sudo systemctl start postgresql
sudo systemctl enable postgresql

# Проверьте настройки в application.yml
```

### Ошибка: `Email уже зарегистрирован`
**Причина:** Пользователь с таким email уже существует

**Решение:** Используйте другой email или удалите пользователя из БД
