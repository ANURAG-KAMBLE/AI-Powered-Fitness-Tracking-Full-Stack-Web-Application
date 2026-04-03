import React, { useState, useEffect } from 'react';
import { Routes, Route, Link, useNavigate } from 'react-router-dom';
import { getToken, getUser, logout, register as apiRegister, login as apiLogin, postActivity, getRecommendations } from './api';
import Login from './components/Login';
import Register from './components/Register';
import ActivityForm from './components/ActivityForm';
import Recommendations from './components/Recommendations';

export default function App() {
  const [tokenState, setTokenState] = useState(getToken());
  const [user, setUser] = useState(getUser());
  const navigate = useNavigate();

  useEffect(() => {
    setTokenState(getToken());
    setUser(getUser());
  }, []);

  function doLogout() {
    logout();
    setTokenState(null);
    setUser(null);
    navigate('/login');
  }

  async function handleLogin(credentials) {
    const { token, user } = await apiLogin(credentials);
    if (token) {
      setTokenState(token);
      setUser(user);
      navigate('/dashboard');
    } else {
      throw new Error('Login failed: no token received');
    }
  }

  async function handleRegister(payload) {
    return apiRegister(payload);
  }

  async function handlePostActivity(payload) {
    return postActivity(payload);
  }

  async function fetchRecommendations() {
    if (!user) throw new Error('no user');
    return getRecommendations(user.id);
  }

  return (
    <div className="app-root" style={{padding:20}}>
      <nav style={{display:'flex',gap:12,marginBottom:20}}>
        <Link to="/">Home</Link>
        {!tokenState && <Link to="/login">Login</Link>}
        {!tokenState && <Link to="/register">Register</Link>}
        {tokenState && <Link to="/dashboard">Dashboard</Link>}
        {tokenState && <button onClick={doLogout}>Logout</button>}
      </nav>

      <main>
        <Routes>
          <Route path="/" element={<Home token={tokenState} user={user} />} />
          <Route path="/login" element={<Login onLogin={handleLogin} />} />
          <Route path="/register" element={<Register onRegister={handleRegister} />} />
          <Route path="/dashboard" element={tokenState ? <Dashboard user={user} onPostActivity={handlePostActivity} fetchRecommendations={fetchRecommendations} /> : <PleaseLogin />} />
        </Routes>
      </main>
    </div>
  );
}

function Home({ token, user }) {
  return (
    <div>
      <h1>Fitness App (Axios)</h1>
      <p>Stored token: {token ? 'yes' : 'no'}</p>
      {token && <p>Logged in as {user?.email}</p>}
    </div>
  );
}

function Dashboard({ user, onPostActivity, fetchRecommendations }) {
  return (
    <div>
      <h2>Dashboard</h2>
      <p>Welcome, {user?.firstName || user?.email}</p>
      <ActivityForm defaultUserId={user?.id} onSubmit={onPostActivity} />
      <Recommendations userId={user?.id} fetchRecommendations={fetchRecommendations} />
    </div>
  );
}

function PleaseLogin() {
  return (
    <div>
      <p>Please login to access the dashboard. <Link to="/login">Go to login</Link></p>
    </div>
  );
}
