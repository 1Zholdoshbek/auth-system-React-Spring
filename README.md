# Production-Ready Authentication System

Полноценная система аутентификации и регистрации пользователей с использованием современных технологий и лучших практик.

## 🚀 Технологии

### Backend
- **Spring Boot 3.2.0** - основной фреймворк
- **Spring Security** - безопасность и аутентификация
- **JWT (JSON Web Tokens)** - токены для авторизации
- **PostgreSQL** - база данных
- **Liquibase** - миграции базы данных (YAML формат)
- **Lombok** - уменьшение boilerplate кода
- **MapStruct** - маппинг между Entity и DTO
- **Swagger/OpenAPI 3** - документация API
- **Maven** - управление зависимостями
- **Java 21** - версия JDK

### Frontend
- **React 18** - UI библиотека (JavaScript, без TypeScript)
- **Zustand** - управление состоянием
- **Axios** - HTTP клиент с interceptors
- **React Router** - маршрутизация
- **TailwindCSS** - стилизация
- **Vite** - быстрый сборщик
- **Node.js 18+** - runtime окружение

## 📁 Структура проекта

```
auth-system/
├── backend/
│   └── src/main/java/com/auth/
│       ├── config/          # Security конфигурация
│       ├── controller/      # REST контроллеры
│       ├── dto/            # Data Transfer Objects
│       ├── entity/         # JPA сущности
│       ├── exception/      # Обработка ошибок
│       ├── mapper/         # MapStruct маппер
│       ├── repository/     # JPA репозитории
│       ├── security/       # JWT фильтры
│       └── service/        # Бизнес-логика (Service/ServiceImpl)
└── frontend/
    └── src/
        ├── components/     # React компоненты
        ├── services/       # API сервисы
        └── store/         # Zustand store
```

## 🔧 Установка и запуск

### Требования
- **Java 21** (JDK, не только JRE!)
- **Node.js 18+** с npm
- **PostgreSQL 14+**
- **Maven 3.8+**

### ⚠️ Важные моменты при установке

#### 1. Установка зависимостей (Ubuntu/Debian)

```bash
# Установка PostgreSQL
sudo apt update
sudo apt install postgresql postgresql-contrib

# Установка Java 21 JDK (обязательно JDK!)
sudo apt install openjdk-21-jdk-headless

# Установка Maven
sudo apt install maven

# Установка Node.js 18
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt install -y nodejs

# Проверка версий
java -version    # должна быть 21
javac -version   # должна быть 21 (если нет - JDK не установлен!)
node -v          # должна быть 18+
npm -v
mvn -v
```

### Backend

1. **Создайте базу данных PostgreSQL:**
```bash
# Войдите как пользователь postgres
sudo -u postgres psql

# В psql выполните:
CREATE DATABASE auth_db;
\q
```

Или одной командой:
```bash
sudo -u postgres psql -c "CREATE DATABASE auth_db;"
```

2. **Настройте application.yml (если нужно):**

По умолчанию используются настройки:
- Database: `auth_db`
- Username: `postgres`
- Password: `postgres`
- Port: `5432`

Если ваши настройки отличаются, отредактируйте `backend/src/main/resources/application.yml`

3. **Соберите и запустите backend:**
```bash
cd backend

# Первая сборка (загрузит все зависимости)
mvn clean install -DskipTests

# Запуск
mvn spring-boot:run
```

**Backend будет доступен на:**
- API: `http://localhost:8080/api`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI docs: `http://localhost:8080/v3/api-docs`

### Frontend

1. **Установите зависимости:**
```bash
cd frontend
npm install
```

2. **Создайте .env файл (опционально):**
```bash
cp .env.example .env
```

По умолчанию frontend подключается к `http://localhost:8080/api`

3. **Запустите frontend:**
```bash
npm run dev
```

**Frontend будет доступен на:** `http://localhost:3000`

## 📡 API Endpoints

### 📖 Swagger Documentation
Полная интерактивная документация API доступна по адресу:
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs

В Swagger UI вы можете:
- Просмотреть все endpoints с описаниями
- Протестировать API прямо в браузере
- Увидеть схемы запросов/ответов
- Авторизоваться с JWT токеном (кнопка "Authorize")

### Публичные (без авторизации)
- `POST /api/auth/register` - Регистрация нового пользователя
- `POST /api/auth/login` - Вход в систему

### Защищенные (требуют JWT токен)
- `GET /api/users/{id}` - Получить пользователя по ID
- `GET /api/users/email/{email}` - Получить пользователя по email
- `GET /api/users` - Получить всех пользователей (только ADMIN)
- `DELETE /api/users/{id}` - Удалить пользователя (только ADMIN)

## 🔐 Безопасность

- **Пароли** хешируются с использованием BCrypt
- **JWT токены** с временем жизни 24 часа
- **CORS** настроен для frontend
- **Валидация** данных на backend и frontend
- **Защищенные роуты** с проверкой ролей
- **Глобальная обработка ошибок**

## 🎨 Особенности

### Backend
- ✅ **Чистая архитектура** - Service/ServiceImpl паттерн
- ✅ **DTO паттерн** - для всех API запросов/ответов
- ✅ **MapStruct** - автоматический маппинг Entity ↔ DTO
- ✅ **Liquibase миграции** - в YAML формате (не XML!)
- ✅ **Swagger/OpenAPI 3** - интерактивная документация API
- ✅ **Отдельные импорты** - без wildcard для оптимизации
- ✅ **@Getter/@Setter** - вместо @Data для лучшей производительности
- ✅ **Глобальная обработка ошибок** - централизованный Exception Handler
- ✅ **JWT Security** - с refresh token support
- ✅ **Валидация** - Bean Validation на всех входных данных
- ✅ **Profile конфигурации** - dev/prod окружения
- ✅ **Java 21** - последняя LTS версия

### Frontend
- ✅ **JavaScript** - без TypeScript для простоты
- ✅ **Современный UI** - TailwindCSS с градиентами
- ✅ **Zustand** - легковесный state management
- ✅ **Axios interceptors** - автоматическое добавление JWT
- ✅ **Защищенные роуты** - ProtectedRoute компонент
- ✅ **Валидация форм** - на клиенте и сервере
- ✅ **Обработка ошибок** - user-friendly сообщения
- ✅ **Responsive дизайн** - работает на всех устройствах
- ✅ **Vite** - мгновенный hot reload

## 📝 Примеры запросов

### Регистрация
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Иван",
    "lastName": "Иванов",
    "email": "ivan@example.com",
    "password": "password123"
  }'
```

### Вход
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "ivan@example.com",
    "password": "password123"
  }'
```

### Ответ
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "email": "ivan@example.com",
  "firstName": "Иван",
  "lastName": "Иванов",
  "role": "USER",
  "expiresAt": "2025-10-04T12:00:00"
}
```

### Использование JWT токена
```bash
# Сохраните токен из ответа
TOKEN="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."

# Используйте его для защищенных endpoints
curl -X GET http://localhost:8080/api/users/1 \
  -H "Authorization: Bearer $TOKEN"
```

## 🐛 Решение проблем

### Backend не запускается

**Проблема:** `error: release version 21 not supported`
- **Решение:** Установите JDK 21 (не только JRE): `sudo apt install openjdk-21-jdk-headless`
- Проверьте: `javac -version` должна показать версию 21

**Проблема:** `Connection refused` к PostgreSQL
- **Решение:** Убедитесь что PostgreSQL запущен: `sudo systemctl start postgresql`
- Проверьте настройки в `application.yml`

**Проблема:** `BUILD FAILURE` при первой сборке
- **Решение:** Это нормально при первом запуске, Maven загружает зависимости
- Повторите: `mvn clean install -DskipTests`

### Frontend не запускается

**Проблема:** `Command 'npm' not found`
- **Решение:** Установите Node.js 18+
- Используйте NodeSource: `curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -`

**Проблема:** Ошибки при `npm install`
- **Решение:** Удалите `node_modules` и `package-lock.json`, повторите `npm install`

**Проблема:** CORS ошибки в браузере
- **Решение:** Убедитесь что backend запущен на порту 8080
- Проверьте что frontend использует правильный API URL

## 🚀 Production Deploy

### Backend
```bash
# Сборка
mvn clean package -DskipTests

# Запуск с production профилем
java -jar target/auth-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

# Настройте переменные окружения:
export DATABASE_URL=jdbc:postgresql://your-host:5432/auth_db
export DATABASE_USERNAME=your_user
export DATABASE_PASSWORD=your_password
export JWT_SECRET=your-secret-key-min-256-bits
```

### Frontend
```bash
# Сборка
npm run build

# Результат в папке dist/
# Деплой на Nginx, Vercel, Netlify и т.д.
```

### Docker
```bash
# Запуск всего стека
docker-compose up --build

# Остановка
docker-compose down
```

## 📄 Лицензия

MIT

## 👨‍💻 Автор

Production-ready authentication system
