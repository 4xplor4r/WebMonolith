import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import api from '../api/galleryApi';

const HomePage = () => {
  const [statistics, setStatistics] = useState(null);
  const [topFive, setTopFive] = useState([]);
  const [albums, setAlbums] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const loadData = async () => {
      setLoading(true);
      setError(null);
      try {
        const [statsRes, albumsRes] = await Promise.all([
          api.getStatistics(),
          api.getAlbumsWithPictures()
        ]);

        setStatistics(statsRes.data);
        setTopFive(statsRes.data.topFivePictures || []);
        
        // Данные приходят в формате [[{"coverPath":"...","name":"..."}, ...]]
        let albumsData = albumsRes.data || [];
        
        // Проверяем, что данные - это массив
        if (Array.isArray(albumsData) && albumsData.length > 0) {
          // Если первый элемент - это массив, значит данные уже в правильном формате
          if (Array.isArray(albumsData[0])) {
            setAlbums(albumsData);
          } else {
            // Если это просто массив альбомов, оборачиваем в один row
            setAlbums([albumsData]);
          }
        } else {
          setAlbums([]);
        }
        
      } catch (error) {
        console.error('Ошибка загрузки данных:', error);
        setError('Не удалось загрузить данные');
        setAlbums([]);
      } finally {
        setLoading(false);
      }
    };
    loadData();
  }, []);

  if (loading) {
    return <div className="loading">Загрузка...</div>;
  }

  if (error) {
    return <div className="error-message">{error}</div>;
  }

  return (
    <>
      <section style={{ marginBottom: '40px' }}>
        <p style={{ 
          fontSize: '18px', 
          lineHeight: '1.6', 
          color: '#333', 
          margin: '10px 0', 
          padding: '10px', 
          background: '#f8f9fa', 
          borderRadius: '6px', 
          borderLeft: '4px solid #e6b800' 
        }}>
          Картин всего: <span style={{ fontWeight: '700', color: '#1a1a2e', fontSize: '20px' }}>
            {statistics?.picturesCount || 0}
          </span>
        </p>
        <p style={{ 
          fontSize: '18px', 
          lineHeight: '1.6', 
          color: '#333', 
          margin: '10px 0', 
          padding: '10px', 
          background: '#f8f9fa', 
          borderRadius: '6px', 
          borderLeft: '4px solid #e6b800' 
        }}>
          Среднее число оценок на картине: <span style={{ fontWeight: '700', color: '#1a1a2e', fontSize: '20px' }}>
            {statistics?.middleEstimate || 0}
          </span>
        </p>
        <p style={{ 
          fontSize: '18px', 
          lineHeight: '1.6', 
          color: '#333', 
          margin: '10px 0', 
          padding: '10px', 
          background: '#f8f9fa', 
          borderRadius: '6px', 
          borderLeft: '4px solid #e6b800' 
        }}>
          Самый залайканый альбом: <span style={{ fontWeight: '700', color: '#1a1a2e', fontSize: '20px' }}>
            {statistics?.mostLikedAlbum || 'Нет данных'}
          </span>
        </p>
      </section>

      <section style={{ 
        marginBottom: '40px', 
        background: 'white', 
        borderRadius: '8px', 
        padding: '25px', 
        boxShadow: '0 2px 10px rgba(0, 0, 0, 0.05)', 
        border: '1px solid #eaeaea' 
      }}>
        <h3>Топ 5 картин</h3>
        {topFive.length === 0 ? (
          <p>Нет данных для отображения</p>
        ) : (
          topFive.map((pic, index) => (
            <div key={pic.pictureName || pic.id || index} style={{ 
              background: '#f8f9fa', 
              padding: '15px', 
              margin: '10px 0', 
              borderRadius: '6px', 
              border: '1px solid #eaeaea',
              transition: 'transform 0.2s ease, box-shadow 0.2s ease',
              cursor: 'pointer'
            }}
            onMouseEnter={(e) => {
              e.currentTarget.style.transform = 'scale(1.02)';
              e.currentTarget.style.boxShadow = '0 4px 15px rgba(0,0,0,0.1)';
            }}
            onMouseLeave={(e) => {
              e.currentTarget.style.transform = 'scale(1)';
              e.currentTarget.style.boxShadow = 'none';
            }}>
              <img 
                src={pic.path} 
                alt={pic.pictureName} 
                style={{ 
                  width: '100%', 
                  height: 'auto', 
                  borderRadius: '6px', 
                  marginBottom: '10px', 
                  boxShadow: '0 2px 8px rgba(0, 0, 0, 0.1)' 
                }}
                onError={(e) => e.target.src = '/storage/default.jpg'}
              />
              <span style={{ 
                color: '#2c3e50', 
                fontSize: '16px', 
                display: 'block', 
                textAlign: 'center', 
                fontWeight: '600', 
                marginTop: '8px' 
              }}>
                {pic.pictureName} ❤️{pic.estimates || 0}
              </span>
            </div>
          ))
        )}
      </section>

      <section style={{ 
        background: '#f8f9fa', 
        borderRadius: '8px', 
        padding: '25px', 
        boxShadow: '0 2px 10px rgba(0, 0, 0, 0.05)', 
        border: '1px solid #eaeaea' 
      }}>
        <h2>Альбомы</h2>
        {albums.length === 0 ? (
          <p>Нет доступных альбомов</p>
        ) : (
          // albums - это массив rows, каждый row - массив альбомов
          albums.map((row, rowIndex) => {
            // Проверяем, что row - это массив
            if (!Array.isArray(row)) {
              console.warn('Row is not an array:', row);
              return null;
            }
            
            return (
              <div key={rowIndex} style={{ 
                display: 'flex', 
                flexWrap: 'wrap', 
                gap: '20px', 
                marginBottom: '20px',
                justifyContent: 'flex-start'
              }}>
                {row.map((album) => (
                  <Link
                    key={album.name}
                    to={`/albums/gallery/${album.name}`}
                    style={{
                      display: 'flex',
                      alignItems: 'center',
                      justifyContent: 'center',
                      padding: '15px 25px',
                      background: `linear-gradient(135deg, rgba(44,62,80,0.85) 0%, rgba(26,26,46,0.85) 100%), url(${album.coverPath})`,
                      backgroundSize: 'cover',
                      backgroundPosition: 'center',
                      color: '#e6b800',
                      textDecoration: 'none',
                      borderRadius: '8px',
                      fontWeight: '600',
                      fontSize: '16px',
                      transition: 'all 0.3s ease',
                      cursor: 'pointer',
                      minWidth: '200px',
                      minHeight: '120px',
                      textAlign: 'center',
                      boxShadow: '0 4px 10px rgba(0, 0, 0, 0.1)',
                      fontFamily: 'Georgia, Times New Roman, serif',
                      flex: '1 1 200px'
                    }}
                    onMouseEnter={(e) => {
                      e.currentTarget.style.transform = 'translateY(-3px)';
                      e.currentTarget.style.boxShadow = '0 6px 15px rgba(0, 0, 0, 0.2)';
                      e.currentTarget.style.color = '#ffd700';
                    }}
                    onMouseLeave={(e) => {
                      e.currentTarget.style.transform = 'translateY(0)';
                      e.currentTarget.style.boxShadow = '0 4px 10px rgba(0, 0, 0, 0.1)';
                      e.currentTarget.style.color = '#e6b800';
                    }}
                  >
                    {album.name}
                  </Link>
                ))}
              </div>
            );
          })
        )}
      </section>
    </>
  );
};

export default HomePage;