import { useNavigate } from 'react-router-dom';
import { useAuthStore } from '../store/authStore';

export default function Dashboard() {
  const navigate = useNavigate();
  const { user, logout } = useAuthStore();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100">
      <nav className="bg-white shadow-md">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between items-center h-16">
            <div className="flex items-center">
              <h1 className="text-2xl font-bold text-blue-600">Auth System</h1>
            </div>
            <div className="flex items-center space-x-4">
              <span className="text-gray-700">
                {user?.firstName} {user?.lastName}
              </span>
              <button
                onClick={handleLogout}
                className="bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700 transition"
              >
                Выйти
              </button>
            </div>
          </div>
        </div>
      </nav>

      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="bg-white rounded-2xl shadow-xl p-8">
          <h2 className="text-3xl font-bold text-gray-900 mb-6">
            Добро пожаловать, {user?.firstName}!
          </h2>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div className="bg-blue-50 p-6 rounded-lg border border-blue-200">
              <h3 className="text-lg font-semibold text-blue-900 mb-2">Информация о профиле</h3>
              <div className="space-y-2 text-gray-700">
                <p><span className="font-medium">ID:</span> {user?.id}</p>
                <p><span className="font-medium">Email:</span> {user?.email}</p>
                <p><span className="font-medium">Имя:</span> {user?.firstName}</p>
                <p><span className="font-medium">Фамилия:</span> {user?.lastName}</p>
                <p><span className="font-medium">Роль:</span> {user?.role}</p>
              </div>
            </div>

            <div className="bg-green-50 p-6 rounded-lg border border-green-200">
              <h3 className="text-lg font-semibold text-green-900 mb-2">Статус аутентификации</h3>
              <div className="space-y-2 text-gray-700">
                <p className="flex items-center">
                  <span className="w-3 h-3 bg-green-500 rounded-full mr-2"></span>
                  Авторизован
                </p>
                <p><span className="font-medium">Токен:</span> Активен</p>
                <p><span className="font-medium">Тип:</span> Bearer</p>
              </div>
            </div>
          </div>

          <div className="mt-8 p-6 bg-gray-50 rounded-lg border border-gray-200">
            <h3 className="text-lg font-semibold text-gray-900 mb-3">О системе</h3>
            <p className="text-gray-700">
              Это production-ready система аутентификации с использованием:
            </p>
            <ul className="mt-3 space-y-2 text-gray-700">
              <li className="flex items-start">
                <span className="text-blue-600 mr-2">✓</span>
                <span><strong>Backend:</strong> Spring Boot, Spring Security, JWT, PostgreSQL, Lombok, MapStruct</span>
              </li>
              <li className="flex items-start">
                <span className="text-blue-600 mr-2">✓</span>
                <span><strong>Frontend:</strong> React, Zustand, Axios, TailwindCSS, React Router</span>
              </li>
              <li className="flex items-start">
                <span className="text-blue-600 mr-2">✓</span>
                <span><strong>Безопасность:</strong> Хеширование паролей (BCrypt), JWT токены, защищенные роуты</span>
              </li>
              <li className="flex items-start">
                <span className="text-blue-600 mr-2">✓</span>
                <span><strong>Архитектура:</strong> Service/ServiceImpl паттерн, DTO, Mapper, Exception Handling</span>
              </li>
            </ul>
          </div>
        </div>
      </main>
    </div>
  );
}
