import React from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const Navbar = () => {
  const { user, logout, isAuthenticated } = useAuth();

  return (
    <nav>
      <ul>
        {!isAuthenticated ? (
          <>
            <li><Link to="/register">Регистрация</Link></li>
            <li><Link to="/login">Вход</Link></li>
          </>
        ) : (
          <>
            <li><span className="welcome-text">Привет, {user?.username}!</span></li>
            <li><button onClick={logout}>Выход</button></li>
          </>
        )}
      </ul>
    </nav>
  );
};

export default Navbar;