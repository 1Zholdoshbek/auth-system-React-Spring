# Frontend - React Authentication UI

## 🚀 Быстрый старт

```bash
# 1. Установите зависимости
npm install

# 2. Запустите dev сервер
npm run dev
```

**Приложение:** http://localhost:3000

## 📋 Требования

- **Node.js 18+** с npm
- **Backend** должен быть запущен на http://localhost:8080

### Установка Node.js (Ubuntu/Debian)
```bash
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt install -y nodejs

# Проверка
node -v  # должна быть 18+
npm -v
```

## 🚀 Технологии

- **React 18** - UI библиотека
- **JavaScript** - без TypeScript для простоты
- **Vite** - Быстрый сборщик с HMR
- **Zustand** - Легковесный state management
- **Axios** - HTTP клиент с interceptors
- **React Router** - Маршрутизация (v6)
- **TailwindCSS** - Utility-first CSS

## Структура

### Components
- `LoginForm.jsx` - Форма входа
- `RegisterForm.jsx` - Форма регистрации
- `Dashboard.jsx` - Главная страница после входа
- `ProtectedRoute.jsx` - HOC для защищенных роутов

### Services
- `api.js` - Axios конфигурация и API методы
  - Request interceptor (добавление JWT токена)
  - Response interceptor (обработка 401 ошибок)

### Store
- `authStore.js` - Zustand store для аутентификации
  - login, register, logout
  - Сохранение токена в localStorage
  - Инициализация при загрузке приложения

## Особенности

### Axios Interceptors
```javascript
// Автоматическое добавление токена ко всем запросам
config.headers.Authorization = `Bearer ${token}`;

// Автоматический редирект при 401
if (error.response?.status === 401) {
  window.location.href = '/login';
}
```

### Protected Routes
```javascript
<ProtectedRoute>
  <Dashboard />
</ProtectedRoute>
```

### State Management
```javascript
const { login, user, isAuthenticated } = useAuthStore();
```

## Запуск

### Development
```bash
npm run dev
```

### Production Build
```bash
npm run build
npm run preview
```

## 🎨 Стилизация

Используется TailwindCSS с кастомными градиентами и современным дизайном:
- **Gradient backgrounds** - красивые переходы цветов
- **Rounded corners** - современные скругленные углы
- **Shadows и transitions** - плавные анимации
- **Responsive design** - адаптивный дизайн для всех устройств
- **Form validation styling** - визуальная обратная связь при ошибках

## 🐛 Решение проблем

### Ошибка: `Command 'npm' not found`
**Причина:** Node.js не установлен

**Решение:**
```bash
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt install -y nodejs
```

### Ошибка: `EACCES: permission denied`
**Причина:** Проблемы с правами npm

**Решение:**
```bash
sudo chown -R $USER:$USER ~/.npm
sudo chown -R $USER:$USER node_modules
```

### Ошибка: `Failed to fetch` при npm install
**Причина:** Проблемы с сетью или кэшем npm

**Решение:**
```bash
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

### CORS ошибки в браузере
**Причина:** Backend не запущен или неверный URL

**Решение:**
1. Убедитесь что backend запущен на http://localhost:8080
2. Проверьте `src/services/api.js` - должен быть правильный API_URL
3. Backend уже настроен для CORS с localhost:3000

### Ошибка: `Cannot find module 'axios'`
**Причина:** Зависимости не установлены

**Решение:**
```bash
npm install
```

## 📦 Сборка для production

```bash
# Сборка
npm run build

# Результат в папке dist/
# Можно деплоить на любой статический хостинг
```

## 🔧 Настройка API URL

По умолчанию используется `http://localhost:8080/api`

Для изменения создайте `.env` файл:
```bash
cp .env.example .env
```

Отредактируйте `.env`:
```
VITE_API_URL=http://your-backend-url/api
```
