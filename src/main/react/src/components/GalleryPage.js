import React, { useState, useEffect } from 'react';
import { useParams, useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import api from '../api/galleryApi';
import './GalleryPage.css';

const GalleryPage = () => {
  const { albumName } = useParams();
  const navigate = useNavigate();
  const location = useLocation();
  const { user, isAuthenticated } = useAuth();
  
  const [pictures, setPictures] = useState([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState('');
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [totalItems, setTotalItems] = useState(0);
  const [sortBy, setSortBy] = useState('pictureName');
  const [error, setError] = useState(null);

  const pageSize = 10;

  useEffect(() => {
    const params = new URLSearchParams(location.search);
    const page = parseInt(params.get('page')) || 0;
    const search = params.get('search') || '';
    const sort = params.get('sortBy') || 'pictureName';
    setCurrentPage(page);
    setSearchTerm(search);
    setSortBy(sort);
  }, [location.search]);

  useEffect(() => {
    const loadPictures = async () => {
      setLoading(true);
      setError(null);
      try {
        let response;
        if (searchTerm && searchTerm.trim()) {
          response = await api.searchPictures(searchTerm, albumName);
          setPictures(response.data || []);
          setTotalPages(1);
          setTotalItems(response.data?.length || 0);
        } else {
          response = await api.getPicturesByAlbum(albumName, currentPage, pageSize, sortBy);
          setPictures(response.data?.content || []);
          setTotalPages(response.data?.totalPages || 0);
          setTotalItems(response.data?.totalElements || 0);
        }
      } catch (error) {
        console.error('Ошибка загрузки картин:', error);
        setError('Не удалось загрузить картины');
        setPictures([]);
        setTotalPages(0);
      } finally {
        setLoading(false);
      }
    };
    loadPictures();
  }, [albumName, currentPage, sortBy, searchTerm]);

  const handleSearch = (e) => {
    e.preventDefault();
    const params = new URLSearchParams();
    if (searchTerm.trim()) params.set('search', searchTerm);
    params.set('page', '0');
    params.set('sortBy', sortBy);
    navigate(`/albums/gallery/${albumName}?${params.toString()}`);
  };

  const handleLike = async (pictureName) => {
    if (!isAuthenticated) {
      navigate('/login');
      return;
    }
    try {
      await api.toggleLike(albumName, pictureName);
      const response = await api.getPicturesByAlbum(albumName, currentPage, pageSize, sortBy);
      setPictures(response.data?.content || []);
    } catch (error) {
      console.error('Ошибка при постановке лайка:', error);
      if (error.response?.status === 401) {
        navigate('/login');
      }
    }
  };

  const handlePageChange = (newPage) => {
    const params = new URLSearchParams(location.search);
    params.set('page', newPage.toString());
    navigate(`/albums/gallery/${albumName}?${params.toString()}`);
  };

  const handleSortChange = (newSort) => {
    const params = new URLSearchParams(location.search);
    params.set('sortBy', newSort);
    params.set('page', '0');
    navigate(`/albums/gallery/${albumName}?${params.toString()}`);
  };

  const handleClearSearch = () => {
    navigate(`/albums/gallery/${albumName}`);
  };

  if (loading) {
    return <div className="loading">Загрузка...</div>;
  }

  return (
    <div className="gallery-page">
      <h2>Альбом: {albumName}</h2>

      <div className="gallery-controls">
        <form onSubmit={handleSearch} className="search-form">
          <input
            type="search"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            placeholder="Поиск по названию и описанию..."
            aria-label="Поиск"
          />
          <button type="submit">Найти</button>
          {searchTerm && (
            <button type="button" onClick={handleClearSearch} className="clear-btn">
              ✕
            </button>
          )}
        </form>

        <div className="sort-controls">
          <span>Сортировать по:</span>
          <button 
            onClick={() => handleSortChange('pictureName')}
            className={sortBy === 'pictureName' ? 'active' : ''}
          >
            названию
          </button>
          <button 
            onClick={() => handleSortChange('estimates')}
            className={sortBy === 'estimates' ? 'active' : ''}
          >
            популярности
          </button>
        </div>
      </div>

      {error && <div className="error-message">{error}</div>}

      <div className="gallery-grid">
        {pictures.length === 0 ? (
          <p className="no-pictures">В этом альбоме пока нет картин.</p>
        ) : (
          pictures.map((picture) => (
            <div key={picture.pictureName || picture.id} className="picture-card">
              <img
                src={picture.path}
                alt={picture.pictureName}
                className="picture-image"
                onError={(e) => e.target.src = '/storage/default.jpg'}
              />
              <div className="picture-info">
                <h3>{picture.pictureName}</h3>
                <p className="description">{picture.description || 'Описание отсутствует'}</p>
                <div className="like-section">
                  <button 
                    onClick={() => handleLike(picture.pictureName)} 
                    className="like-button"
                    title={isAuthenticated ? 'Поставить лайк' : 'Войдите, чтобы ставить лайки'}
                  >
                    ❤️
                  </button>
                  <span>{picture.estimateCount || picture.estimates || 0}</span>
                </div>
              </div>
            </div>
          ))
        )}
      </div>

      {!searchTerm && totalPages > 1 && (
        <div className="pagination">
          <button
            onClick={() => handlePageChange(currentPage - 1)}
            disabled={currentPage === 0}
            className="page-btn"
          >
            Назад
          </button>
          
          {[...Array(Math.min(totalPages, 10))].map((_, i) => {
            let pageNum = i;
            if (totalPages > 10) {
              if (currentPage > 5) {
                pageNum = currentPage - 5 + i;
              }
              if (pageNum >= totalPages) return null;
            }
            return (
              <button
                key={pageNum}
                onClick={() => handlePageChange(pageNum)}
                className={pageNum === currentPage ? 'active' : ''}
              >
                {pageNum + 1}
              </button>
            );
          })}
          
          <button
            onClick={() => handlePageChange(currentPage + 1)}
            disabled={currentPage + 1 >= totalPages}
            className="page-btn"
          >
            Вперед
          </button>
          
          <div className="pagination-info">
            Страница {currentPage + 1} из {totalPages} | Всего картин: {totalItems}
          </div>
        </div>
      )}
    </div>
  );
};

export default GalleryPage;