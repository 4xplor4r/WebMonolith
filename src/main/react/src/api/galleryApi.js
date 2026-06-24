import axios from 'axios';

// Используем переменные окружения
// Если фронтенд запускается отдельно на порту 3000
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8228/api';

// Если фронтенд отдается через Spring Boot, используйте просто '/api'
// const API_BASE_URL = process.env.REACT_APP_API_URL || '/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  withCredentials: true,
});

// Перехватчик для обработки ошибок
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401 || error.response?.status === 403) {
      console.error('Ошибка аутентификации');
    }
    return Promise.reject(error);
  }
);

// ============= СТАТИСТИКА =============
export const getStatistics = () => api.get('/statistics');

// ============= АЛЬБОМЫ =============
export const getAlbumsWithPictures = () => api.get('/albums/home');

// ============= КАРТИНЫ =============
export const getPicturesByAlbum = (albumName, page = 0, size = 10, sortBy = 'pictureName') => 
  api.get(`/albums/gallery/${albumName}`, { 
    params: { page, size, sortBy } 
  });

export const searchPictures = (searchTerm, albumName) => 
  api.get(`/albums/gallery/${albumName}/search`, { 
    params: { search: searchTerm } 
  });

export const toggleLike = (albumName, pictureName) => 
  api.post(`/albums/${albumName}/picture-like/${pictureName}`);

// ============= АУТЕНТИФИКАЦИЯ =============
export const registerUser = (userData) => api.post('/users/register', userData);

export const getCurrentUser = () => api.get('/users/me');

// Вход через стандартную Spring Security форму
export const loginUser = (username, password) => {
  const formData = new URLSearchParams();
  formData.append('username', username);
  formData.append('password', password);
  
  return axios.post('/users/login', formData, {
    headers: {
      'Content-Type': 'application/x-www-form-urlencoded',
    },
    withCredentials: true,
  });
};

export const logoutUser = () => 
  axios.post('/users/logout', null, {
    withCredentials: true,
  });

// Экспортируем все функции как объект api
const apiExports = {
  getStatistics,
  getAlbumsWithPictures,
  getPicturesByAlbum,
  searchPictures,
  toggleLike,
  registerUser,
  getCurrentUser,
  loginUser,
  logoutUser,
};

export default apiExports;